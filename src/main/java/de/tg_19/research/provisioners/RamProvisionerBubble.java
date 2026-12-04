package de.tg_19.research.provisioners;

import org.cloudbus.cloudsim.core.GuestEntity;
import org.cloudbus.cloudsim.provisioners.RamProvisionerSimple;

import java.util.Map;

public class RamProvisionerBubble extends RamProvisionerSimple {

    /**
     * Blocks some arbitrary RAM for other processes which are not part of the simulation.
     * Based on the idea of a bubble sitting in RAM that increases the pressure on the system.
     */
    protected Integer blockedRam = 0;

    /**
     * Creates the RamProvisionerBubble.
     * Simulates a portion of blocked RAM.
     *
     * @param ram The total ram capacity from the host that the provisioner can allocate to VMs.
     * @pre ram>=0
     * @post $none
     */
    public RamProvisionerBubble(int ram) {
        super(ram);
    }

    @Override
    public boolean allocateRamForGuest(GuestEntity guest, int ram) {
        // pretend that the guest requests more RAM than necessary to simulate blocked RAM
        return super.allocateRamForGuest(guest, ram + blockedRam);
    }

    @Override
    public int getAllocatedRamForGuest(GuestEntity guest) {
        return super.getAllocatedRamForGuest(guest);
    }

    @Override
    public void deallocateRamForGuest(GuestEntity guest) {
        super.deallocateRamForGuest(guest);
    }

    @Override
    public boolean isSuitableForGuest(GuestEntity guest, int ram) {
        // isSuitableForGuest calls allocateRamForGuest (overridden here), so don't add blockedRam twice
        return super.isSuitableForGuest(guest, ram);
    }

    @Override
    protected Map<String, Integer> getRamTable() {
        Map<String, Integer> ramTable = super.getRamTable();
        ramTable.put("provisioners.research.tg_19.de.blockedRam", blockedRam);
        return ramTable;
    }

    @Override
    public int getUsedRam() {
        return super.getUsedRam() + blockedRam;
    }

    @Override
    public int getAvailableRam() {
        return super.getAvailableRam() - blockedRam;
    }

    public int getBlockedRam() {
        return blockedRam;
    }

    public void setBlockedRam(int ram) {
        if (ram > getRam() || ram < 0) {
            throw new IllegalArgumentException("The blocked RAM must be >=0 and must not exceed the total RAM.");
        }
        blockedRam = ram;
    }
}
