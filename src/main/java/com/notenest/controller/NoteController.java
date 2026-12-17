package com.notenest.controller;

import com.notenest.model.Note ;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final Map<Long , Note> notes = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    //Create
    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note){
        note.setId(idGenerator.getAndIncrement());
        notes.put(note.getId(), note);
        return ResponseEntity.status(HttpStatus.CREATED).body(note);
    }

    //Read all
    @GetMapping
    public List<Note> getAllNotes(){
        return new ArrayList<>(notes.values());
    }

    //Read one
    @GetMapping("/{id}")
    public ResponseEntity<Note> getOneNote(@PathVariable Long id){
        Note note = notes.get(id) ;
        if( note == null ){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(note);
    }

    //Updte
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote( @PathVariable Long id , @RequestBody Note Updated ) {
        Note existing = notes.get(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }
        existing.setTitle(Updated.getTitle());
        existing.setContent(Updated.getContent());
        return ResponseEntity.ok(existing);
    }
        //Delete
    @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteNote(@PathVariable Long id ){
            if( notes.remove(id) == null ){
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.noContent().build();
        }


}
