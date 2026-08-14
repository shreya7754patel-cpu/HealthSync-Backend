package com.hospital.healthsync.systemmodule.prescriptionmodule.service;

import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentRepository;
import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.medicinemodule.MedicineEntity;
import com.hospital.healthsync.systemmodule.medicinemodule.MedicineRepository;
import com.hospital.healthsync.systemmodule.prescriptionmodule.dto.request.PrescriptionRequestDto;
import com.hospital.healthsync.systemmodule.prescriptionmodule.dto.response.PrescriptionResponseDto;
import com.hospital.healthsync.systemmodule.prescriptionmodule.entity.PrescriptionEntity;
import com.hospital.healthsync.systemmodule.prescriptionmodule.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;


@Service
public class PrescriptionServiceImpl implements PrescriptionService {


    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;


    @Autowired
    private MedicineRepository medicineRepository;





    //save prescription
    @Override
    public PrescriptionResponseDto createPrescription(PrescriptionRequestDto prescriptionRequest) {

        AppointmentEntity appointment = appointmentRepository
                .findByIdAndDeletedFalse(prescriptionRequest.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));


        PrescriptionEntity prescription = new PrescriptionEntity();

        prescription.setDiagnosis(prescriptionRequest.getDiagnosis());
        prescription.setAdvice(prescriptionRequest.getAdvice());
        prescription.setInstructions(prescriptionRequest.getInstructions());
        prescription.setSymptoms(prescriptionRequest.getSymptoms());
        prescription.setPrescriptionDate(
                prescriptionRequest.getPrescriptionDate() != null
                        ? prescriptionRequest.getPrescriptionDate()
                        : LocalDate.now()
        );


        prescription.setAppointment(appointment);

        prescription.setDeleted(false);

         //medicine mapping
        List<MedicineEntity> medicineList =
                medicineRepository.findAllById(
                        prescriptionRequest.getMedicineIds());
        for (MedicineEntity medicines : medicineList) {

            medicines.setPrescription(prescription);

        }

        prescription.setMedicines(medicineList);

        PrescriptionEntity saved = prescriptionRepository.save(prescription);

        medicineRepository.saveAll(medicineList);

        return mapToResponse(saved);

    }




    @Override
    public List<PrescriptionResponseDto> getAllPrescriptions() {


        return prescriptionRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }





    @Override
    public PrescriptionResponseDto getPrescriptionById(Long id) {


        PrescriptionEntity prescription =
                prescriptionRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Prescription not found"));


        return mapToResponse(prescription);

    }



//    @Override
//    public PrescriptionResponseDto updatePrescription(
//            Long id,
//            PrescriptionRequestDto requestDto) {
//
//
//        PrescriptionEntity prescription =
//                prescriptionRepository.findByIdAndDeletedFalse(id)
//                        .orElseThrow(() ->
//                                new ResourceNotFoundException(
//                                        "Prescription not found"));
//
//
//
//        prescription.setDiagnosis(requestDto.getDiagnosis());
//
//        prescription.setSymptoms(requestDto.getSymptoms());
//
//        prescription.setAdvice(requestDto.getAdvice());
//
//        prescription.setInstructions(requestDto.getInstructions());



//        PrescriptionEntity updated =
//                prescriptionRepository.save(prescription);
//
//
//
//        return mapToResponse(updated);

    //}





    @Override
    public PrescriptionResponseDto patchPrescription(
            Long id,
            Map<String,Object> updates) {


        PrescriptionEntity prescription =
                prescriptionRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Prescription not found"));


        if(updates.containsKey("diagnosis")){

            prescription.setDiagnosis(
                    (String) updates.get("diagnosis"));

        }


        if(updates.containsKey("symptoms")){

            prescription.setSymptoms(
                    (String) updates.get("symptoms"));

        }


        if(updates.containsKey("advice")){

            prescription.setAdvice(
                    (String) updates.get("advice"));

        }


        if(updates.containsKey("instructions")){

            prescription.setInstructions(
                    (String) updates.get("instructions"));

        }



        // Medicine Mapping in PATCH
        if(updates.containsKey("medicineIds")){


            List<Integer> ids =
                    (List<Integer>) updates.get("medicineIds");


            List<Long> medicineIds =
                    ids.stream()
                            .map(Long::valueOf)
                            .toList();


            List<MedicineEntity> medicines =
                    medicineRepository.findAllById(medicineIds);


            for(MedicineEntity medicine : medicines){

                medicine.setPrescription(prescription);

            }


            prescription.setMedicines(medicines);


            medicineRepository.saveAll(medicines);

        }



        PrescriptionEntity updated =
                prescriptionRepository.save(prescription);


        return mapToResponse(updated);

    }




    @Override
    public String deletePrescription(Long id) {


        PrescriptionEntity prescription =
                prescriptionRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Prescription not found"));


        prescription.setDeleted(true);


        prescriptionRepository.save(prescription);


        return "Prescription Deleted Successfully";

    }




    //DTO Response----->
        private PrescriptionResponseDto mapToResponse( PrescriptionEntity prescription){



            PrescriptionResponseDto response = new PrescriptionResponseDto();



            response.setId(prescription.getId());
            response.setDiagnosis(prescription.getDiagnosis());
            response.setSymptoms(prescription.getSymptoms());
            response.setAdvice(prescription.getAdvice());
            response.setInstructions(prescription.getInstructions());
            response.setPrescriptionDate(prescription.getPrescriptionDate());



        if(prescription.getAppointment()!=null) {

            response.setAppointmentId(prescription.getAppointment().getId());

        }

            if(prescription.getMedicines()!=null){

                List<Long> medicineIds =
                        prescription.getMedicines()
                                .stream()
                                .map(MedicineEntity::getId)
                                .toList();


                response.setMedicineIds(medicineIds);

            }

            return response;


        }

}



