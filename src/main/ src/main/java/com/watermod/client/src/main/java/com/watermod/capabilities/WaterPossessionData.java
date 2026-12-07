package com.watermod.capabilities;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.attachment.AttachmentType;
public class WaterPossessionData {
    private boolean isWaterForm = false;
    private String possessedPlayerUUID = "";
    private boolean isPossessing = false;
    public boolean isWaterForm() { return isWaterForm; }
    public void setWaterForm(boolean b) { this.isWaterForm = b; }
    public String getPossessedPlayerUUID() { return possessedPlayerUUID; }
    public void setPossessedPlayerUUID(String s) { this.possessedPlayerUUID = s; }
    public boolean isPossessing() { return isPossessing; }
    public void setPossessing(boolean b) { this.isPossessing = b; }
    public CompoundTag save(CompoundTag tag) {
        tag.putBoolean("IsWaterForm", isWaterForm);
        tag.putString("PossessedPlayerUUID", possessedPlayerUUID);
        tag.putBoolean("IsPossessing", isPossessing);
        return tag;
    }
    public static WaterPossessionData load(CompoundTag tag, AttachmentType<WaterPossessionData> type) {
        WaterPossessionData data = new WaterPossessionData();
        data.setWaterForm(tag.getBoolean("IsWaterForm"));
        data.setPossessedPlayerUUID(tag.getString("PossessedPlayerUUID"));
        data.setPossessing(tag.getBoolean("IsPossessing"));
        return data;
    }
}
