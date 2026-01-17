"use strict";
document.addEventListener('DOMContentLoaded', function () {
    var form = document.getElementById('pessoaForm');
    form.addEventListener('submit', function (event) {
        var valid = true;
        // Verificação do campo nome
        var nome = document.getElementById('nome').value;
        var nomeRegex = /^[a-zA-Z\s]+$/;
        if (nome.trim() === '' || !nomeRegex.test(nome) || nome.length < 2 || nome.length > 50) {
            alert('O nome deve ter entre 2 e 50 caracteres e conter apenas letras e espaços.');
            valid = false;
        }
        // Verificação do campo idade
        var idade = document.getElementById('idade').valueAsNumber;
        if (idade <= 0) {
            alert('A idade deve ser positiva.');
            valid = false;
        }
        if (!valid) {
            event.preventDefault();
        }
    });
});
