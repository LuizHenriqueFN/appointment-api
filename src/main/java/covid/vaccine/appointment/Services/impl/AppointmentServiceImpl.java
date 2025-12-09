package covid.vaccine.appointment.Services.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import covid.vaccine.appointment.DTOs.AppointmentDTO;
import covid.vaccine.appointment.Entities.Appointment;
import covid.vaccine.appointment.Entities.HealthUnit;
import covid.vaccine.appointment.Entities.Patient;
import covid.vaccine.appointment.Entities.Vaccine;
import covid.vaccine.appointment.Filters.AppointmentFilter;
import covid.vaccine.appointment.Mappers.AppointmentMapper;
import covid.vaccine.appointment.Models.AppointmentLimit;
import covid.vaccine.appointment.Models.AppointmentRegistrationModel;
import covid.vaccine.appointment.Repositories.AppointmentRepository;
import covid.vaccine.appointment.Repositories.HealthUnitRepository;
import covid.vaccine.appointment.Repositories.PatientRepository;
import covid.vaccine.appointment.Repositories.VaccineRepository;
import covid.vaccine.appointment.Repositories.Specifications.AppointmentSpecifications;
import covid.vaccine.appointment.Services.AppointmentService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentServiceImpl implements AppointmentService {

        private final AppointmentRepository appointmentRepository;
        private final PatientRepository patientRepository;
        private final VaccineRepository vaccineRepository;
        private final HealthUnitRepository healthUnitRepository;

        private final AppointmentSpecifications appointmentSpecifications;
        private final AppointmentMapper appointmentMapper;

        @Override
        @Transactional(readOnly = true)
        public List<AppointmentDTO> listAllAppointments() {
                log.info("Buscando todos os agendamentos com dados completos.");
                List<Appointment> appointments = appointmentRepository.findAllFull();
                return appointmentMapper.toDTOList(appointments);
        }

        @Override
        @Transactional(readOnly = true)
        public List<AppointmentDTO> listAppointments(AppointmentFilter filter) {
                log.info("Buscando agendamentos com o filtro: {}", filter);
                Specification<Appointment> spec = appointmentSpecifications.createSpecification(filter);
                List<Appointment> appointments = appointmentRepository.findAll(spec);
                return appointmentMapper.toDTOList(appointments);
        }

        @Override
        @Transactional(readOnly = true)
        public AppointmentDTO getAppointmentById(Integer id) {
                log.info("Buscando agendamento com o ID: {}", id);
                return appointmentRepository.findByIdFull(id)
                                .map(appointmentMapper::toDTO)
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Agendamento não encontrado com o ID: " + id));
        }

        @Override
        @Transactional
        public AppointmentDTO insertAppointment(AppointmentRegistrationModel newAppointment) {
                // 1. Validar e Buscar Entidades
                Patient patient = patientRepository.findById(newAppointment.getPatientId())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Paciente não encontrado com o ID: " + newAppointment.getPatientId()));

                Vaccine vaccine = vaccineRepository.findById(newAppointment.getVaccineId())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Vacina não encontrada com o ID: " + newAppointment.getVaccineId()));

                HealthUnit healthUnit = healthUnitRepository.findById(newAppointment.getHealthUnitId())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Unidade de Saúde não encontrada com o ID: "
                                                                + newAppointment.getHealthUnitId()));

                // 2. Validar Regras de Negócio (Limites)
                validateAppointmentLimits(newAppointment);

                // 3. Montar Objeto
                Appointment appointment = new Appointment();
                appointment.setAppointmentDate(newAppointment.getAppointmentDate());
                appointment.setAppointmentTime(newAppointment.getAppointmentTime());
                appointment.setStatusDescription("Pendente");
                appointment.setCreationDate(LocalDateTime.now());

                appointment.setPatient(patient);
                appointment.setVaccine(vaccine);
                appointment.setHealthUnit(healthUnit);

                Appointment savedAppointment = appointmentRepository.save(appointment);
                log.info("Agendamento inserido com sucesso. ID: {}", savedAppointment.getId());

                return appointmentMapper.toDTO(savedAppointment);
        }

        @Override
        @Transactional
        public AppointmentDTO updateAppointment(Integer id, AppointmentRegistrationModel newAppointment) {
                Appointment appointment = appointmentRepository.findById(id)
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Agendamento não encontrado com o ID: " + id));

                Patient patient = patientRepository.findById(newAppointment.getPatientId())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Paciente não encontrado com o ID: " + newAppointment.getPatientId()));

                Vaccine vaccine = vaccineRepository.findById(newAppointment.getVaccineId())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Vacina não encontrada com o ID: " + newAppointment.getVaccineId()));

                HealthUnit healthUnit = healthUnitRepository.findById(newAppointment.getHealthUnitId())
                                .orElseThrow(() -> new EntityNotFoundException(
                                                "Unidade de Saúde não encontrada com o ID: "
                                                                + newAppointment.getHealthUnitId()));

                appointment.setAppointmentDate(newAppointment.getAppointmentDate());
                appointment.setAppointmentTime(newAppointment.getAppointmentTime());
                appointment.setStatusDescription(newAppointment.getStatusDescription());

                appointment.setPatient(patient);
                appointment.setVaccine(vaccine);
                appointment.setHealthUnit(healthUnit);

                Appointment updatedAppointment = appointmentRepository.save(appointment);
                log.info("Agendamento atualizado com sucesso. ID: {}", updatedAppointment.getId());
                return appointmentMapper.toDTO(updatedAppointment);
        }

        @Override
        @Transactional
        public void deleteAppointment(Integer id) {
                if (!appointmentRepository.existsById(id)) {
                        throw new EntityNotFoundException("Agendamento não encontrado com o ID: " + id);
                }
                appointmentRepository.deleteById(id);
                log.info("Agendamento deletado com sucesso. ID: {}", id);
        }

        @Override
        @Transactional(readOnly = true)
        public AppointmentLimit getAppointmentLimit(AppointmentLimit appointmentLimit) {
                // CORREÇÃO: Usando setter em vez de construtor gigante

                // Limite por dia
                AppointmentFilter dayFilter = new AppointmentFilter();
                dayFilter.setAppointmentDate(appointmentLimit.getAppointmentDate());

                Specification<Appointment> daySpec = appointmentSpecifications.createSpecification(dayFilter);
                appointmentLimit.setDayLimit((int) appointmentRepository.count(daySpec));

                // Limite por horário
                AppointmentFilter timeFilter = new AppointmentFilter();
                timeFilter.setAppointmentDate(appointmentLimit.getAppointmentDate());
                timeFilter.setAppointmentTime(appointmentLimit.getAppointmentTime());

                Specification<Appointment> timeSpec = appointmentSpecifications.createSpecification(timeFilter);
                appointmentLimit.setTimeLimit((int) appointmentRepository.count(timeSpec));

                return appointmentLimit;
        }

        private void validateAppointmentLimits(AppointmentRegistrationModel newAppointment) {
                // CORREÇÃO: Usando setter em vez de construtor gigante

                // Regra: Máximo 2 agendamentos por horário
                AppointmentFilter timeFilter = new AppointmentFilter();
                timeFilter.setAppointmentDate(newAppointment.getAppointmentDate());
                timeFilter.setAppointmentTime(newAppointment.getAppointmentTime());

                Specification<Appointment> timeSpec = appointmentSpecifications.createSpecification(timeFilter);
                long appointmentsInSameTime = appointmentRepository.count(timeSpec);
                if (appointmentsInSameTime >= 2) {
                        log.warn("Limite de agendamentos excedido para o horário: {} {}",
                                        newAppointment.getAppointmentDate(),
                                        newAppointment.getAppointmentTime());
                        throw new IllegalStateException("Limite de 2 agendamentos por horário já foi atingido.");
                }

                // Regra: Máximo 20 agendamentos por dia
                AppointmentFilter dayFilter = new AppointmentFilter();
                dayFilter.setAppointmentDate(newAppointment.getAppointmentDate());

                Specification<Appointment> daySpec = appointmentSpecifications.createSpecification(dayFilter);
                long appointmentsInSameDay = appointmentRepository.count(daySpec);
                if (appointmentsInSameDay >= 20) {
                        log.warn("Limite de agendamentos excedido para o dia: {}", newAppointment.getAppointmentDate());
                        throw new IllegalStateException("Limite de 20 agendamentos por dia já foi atingido.");
                }
        }
}