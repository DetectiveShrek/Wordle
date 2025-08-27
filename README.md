# Wordle (Java Console Edition)

A simple text-based version of the Wordle game written in Java.  
The player has 6 attempts to guess a random 5-letter word chosen from a dictionary file.  
After each guess, feedback is given to help the player refine their guesses.  

---

## Features
- Loads valid words from `words.txt`  
- Randomly selects a 5-letter target word  
- Player gets 6 attempts to guess correctly  
- Feedback system:  
  - `G` = correct letter in the correct spot  
  - `Y` = correct letter but in the wrong spot  
  - `_` = letter not in the word  
- Validates guesses (must be 5 letters and present in dictionary)  

---

## Project Structure
- wordle.java # Main game source file
- words.txt # Dictionary file with valid words (one per line)
- README.md # Project documentation

## Gameplay Example
=== Wordle ===
Guess the 5-letter word
Attempt 1: apple
Feedback: G__Y_
Attempt 2: world
Feedback: GG___
Attempt 3: words
Feedback: GGGGG
GG You're right :) The word was: words
