const wordContainer = document.getElementById('wordContainer');
const wrongLettersEl = document.getElementById('wrongLetters');
const resetBtn = document.getElementById('resetBtn');
const message = document.getElementById('message');
const keyboard = document.getElementById('keyboard');
const figureParts = document.querySelectorAll('.figure-part');

const words = [
    'PROGRAMACAO', 'PYTHON', 'JAVA', 'COMPUTADOR', 'TECLADO',
    'MONITOR', 'ALGORITMO', 'VARIAVEL', 'FUNCAO', 'INTERNET',
    'SOFTWARE', 'HARDWARE', 'DESENVOLVEDOR', 'INTELIGENCIA',
    'ARTIFICIAL', 'DADOS', 'PROCESSADOR', 'MEMORIA', 'NUVEM',
    'SEGURANCA', 'CRIPTOGRAFIA'
];

let selectedWord = '';
let guessedLetters = [];
let wrongLetters = [];
let gameOver = false;

function initGame() {
    selectedWord = words[Math.floor(Math.random() * words.length)];
    guessedLetters = [];
    wrongLetters = [];
    gameOver = false;
    
    message.innerText = '';
    message.style.color = 'white';
    wrongLettersEl.innerText = '';
    
    figureParts.forEach(part => part.style.display = 'none');
    
    createKeyboard();
    displayWord();
}

function displayWord() {
    wordContainer.innerHTML = selectedWord
        .split('')
        .map(letter => `<span>${guessedLetters.includes(letter) ? letter : '_'}</span>`)
        .join('');

    const innerWord = wordContainer.innerText.replace(/\n/g, '');
    if (innerWord === selectedWord) {
        message.innerText = 'Parabéns! Você venceu! 🎉';
        message.style.color = '#2ecc71';
        gameOver = true;
        disableKeyboard();
    }
}

function updateWrongLetters() {
    wrongLettersEl.innerText = wrongLetters.join(', ');
    
    figureParts.forEach((part, index) => {
        if (index < wrongLetters.length) {
            part.style.display = 'block';
        }
    });

    if (wrongLetters.length === figureParts.length) {
        message.innerText = `Game Over! A palavra era: ${selectedWord}`;
        message.style.color = '#e74c3c';
        gameOver = true;
        disableKeyboard();
    }
}

function createKeyboard() {
    keyboard.innerHTML = '';
    const letters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ';
    
    letters.split('').forEach(letter => {
        const btn = document.createElement('button');
        btn.innerText = letter;
        btn.classList.add('key');
        btn.onclick = () => handleGuess(letter, btn);
        keyboard.appendChild(btn);
    });
}

function handleGuess(letter, btn) {
    if (gameOver) return;

    btn.disabled = true;
    
    if (selectedWord.includes(letter)) {
        guessedLetters.push(letter);
        displayWord();
    } else {
        wrongLetters.push(letter);
        updateWrongLetters();
    }
}

function disableKeyboard() {
    const buttons = document.querySelectorAll('.key');
    buttons.forEach(btn => btn.disabled = true);
}

resetBtn.addEventListener('click', initGame);

// Iniciar o jogo
initGame();
