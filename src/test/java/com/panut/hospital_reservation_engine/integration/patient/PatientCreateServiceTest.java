package com.panut.hospital_reservation_engine.integration.patient;

import com.panut.hospital_reservation_engine.api.data.hospital.HospitalCreateData;
import com.panut.hospital_reservation_engine.api.data.patients.patient.PatientCreateData;
import com.panut.hospital_reservation_engine.application.backend.hospital.impl.HospitalCreateServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.patients.patient.impl.PatientCreateServiceImpl;
import com.panut.hospital_reservation_engine.core.model.infolist.common.BloodTypeEnum;
import com.panut.hospital_reservation_engine.core.model.infolist.common.GenderEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.Patient;
import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.concurrent.locks.Lock;

@Transactional
public class PatientCreateServiceTest implements IntegrationDevTest {
    @Autowired
    private PatientCreateServiceImpl patientCreateService;

    @Autowired
    private HospitalCreateServiceImpl hospitalCreateService;

    @Test
    public void createTest() {
        HospitalCreateData hospitalCreateData = new HospitalCreateData();
        hospitalCreateData.setAddress("addddd");
        hospitalCreateData.setName("nameee");
        hospitalCreateData.setEmail("wros2k5o2ko2@gmail.com");
        hospitalCreateData.setPhone("phone2525");
        hospitalCreateData.setRegistrationNumber("regisNumbarrrrrrr");

        Hospital hospital = hospitalCreateService.createHospital(hospitalCreateData);
        Assertions.assertNotNull(hospital);

        PatientCreateData data = new PatientCreateData();
        data.setAddress("address");
        data.setDateOfBirth(LocalDate.now());
        data.setBloodTypeEnum(BloodTypeEnum.A_NEGATIVE);
        data.setFirstName("firstname");
        data.setLastName("lastname");
        data.setGenderEnum(GenderEnum.FEMALE);
        data.setEmergencyContact("emergencyContact");
        data.setHospitalId(hospital.getHospitalId());
        data.setPatientUserAccountName(null);

        Patient patient = patientCreateService.createPatient(data);
        Assertions.assertNotNull(patient);
        Assertions.assertNull(patient.getUser());

    }
}
