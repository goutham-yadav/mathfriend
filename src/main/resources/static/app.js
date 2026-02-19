const API_BASE_URL = 'http://localhost:8081/api/math';

document.addEventListener('DOMContentLoaded', () => {
    const operationSelect = document.getElementById('operation');
    const numbersInput = document.getElementById('numbers');
    const calculateBtn = document.getElementById('calculateBtn');
    const resultContainer = document.getElementById('result');

    // Update placeholder based on selected operation
    operationSelect.addEventListener('change', () => {
        const operation = operationSelect.value;
        updateInputPlaceholder(operation, numbersInput);
    });

    // Calculate button click handler
    calculateBtn.addEventListener('click', async () => {
        await performCalculation();
    });

    // Enter key handler
    numbersInput.addEventListener('keypress', (e) => {
        if (e.key === 'Enter') {
            performCalculation();
        }
    });

    function updateInputPlaceholder(operation, input) {
        const placeholders = {
            'add': 'e.g., 10, 20, 30',
            'subtract': 'e.g., 100, 30, 10',
            'multiply': 'e.g., 5, 4, 2',
            'divide': 'e.g., 100, 5, 2',
            'power': 'e.g., 2, 8 (base, exponent)',
            'sqrt': 'e.g., 25',
            'modulo': 'e.g., 17, 5',
            'gcd': 'e.g., 48, 18, 12',
            'lcm': 'e.g., 4, 6, 8',
            'factorial': 'e.g., 5',
            'average': 'e.g., 10, 20, 30, 40',
            'max': 'e.g., 5, 12, 8, 3',
            'min': 'e.g., 5, 12, 8, 3'
        };
        input.placeholder = placeholders[operation] || 'Enter numbers';
    }

    async function performCalculation() {
        const operation = operationSelect.value;
        const numbersText = numbersInput.value.trim();

        if (!numbersText) {
            showError('Please enter numbers');
            return;
        }

        // Parse numbers
        const numbers = parseNumbers(numbersText);
        if (numbers.length === 0) {
            showError('Please enter valid numbers');
            return;
        }

        // Disable button during calculation
        calculateBtn.disabled = true;
        calculateBtn.textContent = 'Calculating...';

        try {
            const response = await fetch(`${API_BASE_URL}/calculate`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    operation: operation,
                    numbers: numbers
                })
            });

            const data = await response.json();

            if (data.success) {
                showResult(data);
            } else {
                showError(data.message || 'Calculation failed');
            }
        } catch (error) {
            console.error('Error:', error);
            showError('Failed to connect to server. Make sure the backend is running on port 8080.');
        } finally {
            calculateBtn.disabled = false;
            calculateBtn.textContent = 'Calculate';
        }
    }

    function parseNumbers(text) {
        return text
            .split(',')
            .map(num => num.trim())
            .filter(num => num !== '')
            .map(num => {
                const parsed = parseFloat(num);
                if (isNaN(parsed)) {
                    throw new Error(`Invalid number: ${num}`);
                }
                return parsed;
            });
    }

    function showResult(data) {
        resultContainer.className = 'result-container show result-success';
        
        const operationName = getOperationName(data.operation);
        const inputsText = formatArray(data.inputs);
        
        resultContainer.innerHTML = `
            <div class="result-title">✓ ${operationName}</div>
            <div class="result-value">${formatResult(data.result)}</div>
            <div class="result-details">
                <strong>Input:</strong> ${inputsText}
            </div>
        `;

        // Scroll to result
        resultContainer.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
    }

    function showError(message) {
        resultContainer.className = 'result-container show result-error';
        resultContainer.innerHTML = `
            <div class="result-title">✗ Error</div>
            <div class="result-details">${message}</div>
        `;

        // Scroll to result
        resultContainer.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
    }

    function getOperationName(operation) {
        const names = {
            'add': 'Addition',
            'subtract': 'Subtraction',
            'multiply': 'Multiplication',
            'divide': 'Division',
            'power': 'Power',
            'sqrt': 'Square Root',
            'modulo': 'Modulo',
            'gcd': 'GCD',
            'lcm': 'LCM',
            'factorial': 'Factorial',
            'average': 'Average',
            'max': 'Maximum',
            'min': 'Minimum'
        };
        return names[operation] || operation;
    }

    function formatResult(value) {
        // Check if it's an integer
        if (value === Math.floor(value)) {
            return value.toString();
        }
        // Round to 10 decimal places and remove trailing zeros
        return parseFloat(value.toFixed(10)).toString();
    }

    function formatArray(arr) {
        return arr.map(num => formatResult(num)).join(', ');
    }

    // Initialize placeholder
    updateInputPlaceholder(operationSelect.value, numbersInput);
});
