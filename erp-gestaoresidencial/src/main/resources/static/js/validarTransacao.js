"use strict";
document.addEventListener('DOMContentLoaded', function () {
    var form = document.getElementById('transacaoForm');
    form.addEventListener('submit', function (event) {
        var valid = true;
        // Verificação do campo valor
        var valor = document.getElementById('valor').valueAsNumber;
        if (valor <= 0) {
            alert('O valor deve ser positivo.');
            valid = false;
        }
        // Verificação do campo descrição
        var descricao = document.getElementById('descricao').value;
        var descricaoRegex = /^[a-zA-Z0-9\s]+$/;
        if (descricao.trim() === '' || !descricaoRegex.test(descricao) || descricao.length < 5 || descricao.length > 100) {
            alert('A descrição deve ter entre 5 e 100 caracteres e conter apenas letras, números e espaços.');
            valid = false;
        }
        // Verificação do campo tipo
        var tipo = document.getElementById('tipo').value;
        var tiposValidos = ['receita', 'despesa'];
        if (tipo === '' || !tiposValidos.includes(tipo)) {
            alert('Selecione um tipo válido.');
            valid = false;
        }
        // Verificação do campo pessoa
        var pessoa = document.getElementById('pessoa').value;
        var pessoaSelect = document.getElementById('pessoa');
        var pessoaSelecionada = Array.from(pessoaSelect.options).some(function (option) { return option.value === pessoa; });
        if (pessoa === '' || !pessoaSelecionada) {
            alert('Selecione uma pessoa válida.');
            valid = false;
        }
        if (!valid) {
            event.preventDefault();
        }
    });
});
