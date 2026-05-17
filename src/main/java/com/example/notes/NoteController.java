package com.example.notes;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    private static final String REDIRECT = "redirect:/";

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("notes", noteRepository.findAll());
        return "index";
    }

    @PostMapping("/notes")
    public String addNote(@RequestParam String text) {
        if (!text.isBlank()) {
            noteRepository.save(new Note(text));
        }
        return REDIRECT;
    }

    @PostMapping("/notes/{id}/edit")
    public String editNote(@PathVariable Long id, @RequestParam String text) {
        Note note = noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Note not found"));
        note.setText(text);
        noteRepository.save(note);
        return REDIRECT;
    }

        @PostMapping("/notes/{id}/delete")
        public String deleteNote (@PathVariable Long id){
            noteRepository.deleteById(id);
            return REDIRECT;
        }
    }
