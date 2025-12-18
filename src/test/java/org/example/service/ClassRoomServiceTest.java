package org.example.service;

import org.example.model.ClassRoom;
import org.example.repository.ClassRoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ClassRoomService.
 */
class ClassRoomServiceTest {
    private ClassRoomService classRoomService;

    @BeforeEach
    void setUp() {
        classRoomService = new ClassRoomService();
        ClassRoomRepository.getInstance().clear();
    }

    @Test
    void testCreateClassRoom_Success() {
        ClassRoom classRoom = classRoomService.createClassRoom(
            "Preschool A", "TCH-001", 20, "3-4 years"
        );

        assertNotNull(classRoom);
        assertEquals("Preschool A", classRoom.getClassName());
        assertEquals(20, classRoom.getCapacity());
        assertEquals(0, classRoom.getCurrentEnrollment());
    }

    @Test
    void testCreateClassRoom_InvalidCapacity_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            classRoomService.createClassRoom(
                "Preschool A", "TCH-001", -5, "3-4 years"
            );
        });
    }

    @Test
    void testCreateClassRoom_DuplicateName_ThrowsException() {
        classRoomService.createClassRoom(
            "Preschool A", "TCH-001", 20, "3-4 years"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            classRoomService.createClassRoom(
                "Preschool A", "TCH-002", 25, "3-4 years"
            );
        });
    }

    @Test
    void testGetClassRoomByName_NotFound_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            classRoomService.getClassRoomByName("NONEXISTENT");
        });
    }
}

