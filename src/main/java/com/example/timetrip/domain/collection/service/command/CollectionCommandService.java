package com.example.timetrip.domain.collection.service.command;

import com.example.timetrip.domain.collection.dto.CollectionResponseDTO;
import com.example.timetrip.domain.user.entity.User;

public interface CollectionCommandService {

    CollectionResponseDTO.CollectionItemAcquireResponse acquireItem(User user, Long collectionItemId, String language);
}
