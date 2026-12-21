# Random Name Picker

A lightweight random winner generator available in both a **Java console version** (`Picker.java`) and an interactive **web version** (`index.html`). Built to practice core Java collections/randomization and vanilla JavaScript DOM manipulation.

## Features

### Web Version (`index.html`)
- Dynamic input form based on the number of participants (up to 100)
- Input validation for empty entries and case-insensitive **duplicate name detection**
- Instant random winner selection
- **Round-by-round winner history** tracking
- One-click reset to start a new session
- Clean, mobile-friendly card UI

### Java CLI Version (`Picker.java`)
- Accepts participant count and names via `Scanner`
- Stores participants in an `ArrayList<String>`
- Selects a random winner using `java.util.Random`

## Tech Stack

- **Web:** HTML5, CSS3, Vanilla JavaScript
- **CLI:** Java (`ArrayList`, `Scanner`, `Random`)

## Getting Started

### Run the Web Version
1. Clone the repository:
   ```bash
   git clone https://github.com/shekharchari/-Random-Name-Picker.git
   cd -Random-Name-Picker
   ```
2. Open `index.html` in any web browser.

### Run the Java CLI Version
```bash
javac Picker.java
java Picker
```

## Author

**Shekhar Chari**  
GitHub: [@shekharchari](https://github.com/shekharchari)
