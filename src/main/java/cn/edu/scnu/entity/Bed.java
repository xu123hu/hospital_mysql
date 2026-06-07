package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "bed")
@IdClass(Bed.BedId.class)
public class Bed {
    @Id
    @Column(name = "ward_id", length = 6)
    private String wardId;

    @Id
    @Column(name = "bed_no", length = 4)
    private String bedNo;

    @Column(name = "bed_status", nullable = false, columnDefinition = "ENUM('空闲','已占用')")
    private String bedStatus = "空闲";

    @ManyToOne
    @JoinColumn(name = "ward_id", insertable = false, updatable = false)
    private Ward ward;

    public static class BedId implements Serializable {
        private String wardId;
        private String bedNo;
        public BedId() {}
        public BedId(String wardId, String bedNo) { this.wardId = wardId; this.bedNo = bedNo; }
        public String getWardId() { return wardId; }
        public void setWardId(String wardId) { this.wardId = wardId; }
        public String getBedNo() { return bedNo; }
        public void setBedNo(String bedNo) { this.bedNo = bedNo; }
    }

    public Bed() {}
    public String getWardId() { return wardId; }
    public void setWardId(String wardId) { this.wardId = wardId; }
    public String getBedNo() { return bedNo; }
    public void setBedNo(String bedNo) { this.bedNo = bedNo; }
    public String getBedStatus() { return bedStatus; }
    public void setBedStatus(String bedStatus) { this.bedStatus = bedStatus; }
    public Ward getWard() { return ward; }
    public void setWard(Ward ward) { this.ward = ward; }
}
