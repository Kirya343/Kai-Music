package org.kirya343.audio.internal.datasource;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AudioFileRepository extends 
    JpaRepository<AudioFileModel, Long>,
    JpaSpecificationExecutor<AudioFileModel>  {

    List<AudioFileModel> findByOwnerId(Long ownerId);
    
}