package com.safgroup.SCreacionDeUsuarios.Class;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.util.Date;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@NoArgsConstructor
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class SuperClass implements Serializable {


    @Column(name = "created_by")
    private String createdBy;
 

    @Column(name = "created_date")
    private Date creatDate;
 
   
    @Column(name = "update_date")
    private Date updateDate;
 

    @Column(name = "update_by")
    private String updatedBy;
 
    @PrePersist
    private void preSave(){
        creatDate = new Date();
    }
 
    @PreUpdate
    private void preUpdate(){
        updateDate = new Date();
    }

}