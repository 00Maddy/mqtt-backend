package com.liv.mqtt.admin.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.liv.mqtt.domain.entity.ApplicationSetting;
import com.liv.mqtt.domain.repository.ApplicationSettingRepository;

@Service
public class ApplicationSettingService {

    @Autowired
    private ApplicationSettingRepository repository;

    @Cacheable(value = "settingsCache", key = "#key")
    public String getSetting(String key) {
        // Cache miss: fetch from database
        Optional<ApplicationSetting> settingOpt = repository.findBySettingKey(key);
        return settingOpt.map(ApplicationSetting::getSettingValue).orElse(null);
    }

    @CachePut(value = "settingsCache", key = "#key")
    public String updateSetting(String key, String value) {
        ApplicationSetting setting = repository.findBySettingKey(key)
                .orElse(new ApplicationSetting());
        setting.setSettingKey(key);
        setting.setSettingValue(value);
        setting.setUpdatedAt(LocalDateTime.now());

        repository.save(setting);
        return value;
    }

    @CacheEvict(value = "settingsCache", key = "#key")
    public void deleteSetting(String key) {
        repository.deleteBySettingKey(key);
    }
}
