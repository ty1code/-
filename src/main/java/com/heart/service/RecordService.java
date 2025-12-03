package com.heart.service;

import com.heart.domain.StoryRecord;

import java.util.List;

public interface RecordService {

    void saveStory(StoryRecord storyRecord);

    List<StoryRecord> getStory();


    void deleteStory(int id);



}
