package de.tg_19.research.provisioners;

import org.cloudbus.cloudsim.core.GuestEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RamProvisionerBubbleTest {

    private RamProvisionerBubble ramProvisionerBubble;

    @Mock
    GuestEntity guest;

    @BeforeEach
    void prepareRamProvisionerBubble() {
        ramProvisionerBubble = new RamProvisionerBubble(1024);
    }

    @Test
    @DisplayName("setBlockedRam_rejectsInvalid")
    void setBlockedRam_rejectsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> ramProvisionerBubble.setBlockedRam(-1024));
        assertThrows(IllegalArgumentException.class, () -> ramProvisionerBubble.setBlockedRam(2048));
    }

    @Test
    @DisplayName("setBlockedRam_valueSaved")
    void setBlockedRam_valueSaved() {
        ramProvisionerBubble.setBlockedRam(256);
        assertEquals(256, ramProvisionerBubble.getBlockedRam());
    }

    @Test
    @DisplayName("getAvailableRam_considersBlockedRam")
    void getAvailableRam_considersBlockedRam() {
        ramProvisionerBubble.setBlockedRam(256);
        assertEquals(768, ramProvisionerBubble.getAvailableRam());
    }

    @Test
    @DisplayName("allocateRamForGuest_considersBlockedRam_requestedRamFits")
    void allocateRamForGuest_considersBlockedRam_requestedRamFits() {
        ramProvisionerBubble.setBlockedRam(256);
        assertTrue(ramProvisionerBubble.allocateRamForGuest(guest, 512));
    }

    @Test
    @DisplayName("allocateRamForGuest_considersBlockedRam_requestedRamExceeds")
    void allocateRamForGuest_considersBlockedRam_requestedRamExceeds() {
        ramProvisionerBubble.setBlockedRam(256);
        when(guest.getRam()).thenReturn(800);
        assertFalse(ramProvisionerBubble.allocateRamForGuest(guest, 800));
    }

}
