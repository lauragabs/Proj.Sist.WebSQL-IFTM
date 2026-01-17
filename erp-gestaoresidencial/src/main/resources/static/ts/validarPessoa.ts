document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('pessoaForm') as HTMLFormElement;

    form.addEventListener('submit', (event) => {
        let valid = true;

        // Verificação do campo nome
        const nome = (document.getElementById('nome') as HTMLInputElement).value;
        const nomeRegex = /^[a-zA-Z\s]+$/;
        if (nome.trim() === '' || !nomeRegex.test(nome) || nome.length < 2 || nome.length > 50) {
            alert('O nome deve ter entre 2 e 50 caracteres e conter apenas letras e espaços.');
            valid = false;
        }

        // Verificação do campo idade
        const idade = (document.getElementById('idade') as HTMLInputElement).valueAsNumber;
        if (idade <= 0) {
            alert('A idade deve ser positiva.');
            valid = false;
        }

        if (!valid) {
            event.preventDefault();
        }
    });
});