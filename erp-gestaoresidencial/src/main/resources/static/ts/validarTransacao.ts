document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('transacaoForm') as HTMLFormElement;

    form.addEventListener('submit', (event) => {
        let valid = true;

        // Verificação do campo valor
        const valor = (document.getElementById('valor') as HTMLInputElement).valueAsNumber;
        if (valor <= 0) {
            alert('O valor deve ser positivo.');
            valid = false;
        }

        // Verificação do campo descrição
        const descricao = (document.getElementById('descricao') as HTMLInputElement).value;
        const descricaoRegex = /^[a-zA-Z0-9\s]+$/;
        if (descricao.trim() === '' || !descricaoRegex.test(descricao) || descricao.length < 5 || descricao.length > 100) {
            alert('A descrição deve ter entre 5 e 100 caracteres e conter apenas letras, números e espaços.');
            valid = false;
        }

        // Verificação do campo tipo
        const tipo = (document.getElementById('tipo') as HTMLSelectElement).value;
        const tiposValidos = ['receita', 'despesa'];
        if (tipo === '' || !tiposValidos.includes(tipo)) {
            alert('Selecione um tipo válido.');
            valid = false;
        }

        // Verificação do campo pessoa
        const pessoa = (document.getElementById('pessoa') as HTMLSelectElement).value;
        const pessoaSelect = document.getElementById('pessoa') as HTMLSelectElement;
        const pessoaSelecionada = Array.from(pessoaSelect.options).some(option => option.value === pessoa);
        if (pessoa === '' || !pessoaSelecionada) {
            alert('Selecione uma pessoa válida.');
            valid = false;
        }

        if (!valid) {
            event.preventDefault();
        }
    });
});