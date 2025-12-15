package com.example.si.Interface;

import java.io.IOException;
import java.util.List;

public interface IProgressive {
    boolean loadKnowledgeBaseSet(String filename) throws IOException;
    boolean loadFactSet(String filename) throws IOException;
    void eraseFactSet();
    void eraseKnowledgeBase();
    List<String> returnCurrentFactSet();
    List<String> execute();
}
