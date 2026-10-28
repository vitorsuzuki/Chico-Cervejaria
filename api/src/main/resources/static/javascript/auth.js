const API_URL = "/api/cadastro";

function toast(message, type = 'success') {
    const region = document.getElementById('toast-region');
    if (!region) return;
    const el = document.createElement('div');
    el.className = `toast ${type}`;
    el.textContent = message;
    region.appendChild(el);
    setTimeout(() => el.remove(), 3300);
}

document.addEventListener('DOMContentLoaded', () => {
    const formLogin = document.getElementById('form-login');
    const formCadastro = document.getElementById('form-cadastro');

    if (formLogin) {
        formLogin.addEventListener('submit', async (e) => {
            e.preventDefault();
            const email = document.getElementById('login-email').value;
            const senha = document.getElementById('login-senha').value;

            try {
                const response = await fetch(`${API_URL}/login`, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ email, senha })
                });

                if (!response.ok) {
                    // Tenta ler a mensagem formatada pelo GlobalExceptionHandler
                    let mensagemErro = 'Falha ao autenticar.';
                    try {
                        const erroJson = await response.json();
                        mensagemErro = erroJson.error || erroJson.message || mensagemErro;
                    } catch (_) {
                        mensagemErro = await response.text();
                    }
                    throw new Error(mensagemErro);
                }

                const usuario = await response.json();
                localStorage.setItem('chico_user', JSON.stringify({ id: usuario.id, nome: usuario.nome }));

                toast('Login realizado com sucesso!');
                setTimeout(() => {
                    window.location.href = '/dashboard.html';
                }, 1000);

            } catch (err) {
                // Exibe a mensagem limpa no toast vermelho sem recarregar a página
                toast(err.message, 'error');
            }
        });
    }

    if (formCadastro) {
        formCadastro.addEventListener('submit', async (e) => {
            e.preventDefault();
            const nome = document.getElementById('cad-nome').value;
            const email = document.getElementById('cad-email').value;
            const senha = document.getElementById('cad-senha').value;

            try {
                const response = await fetch(API_URL, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({ nome, email, senha })
                });

                if (!response.ok) {
                    const erro = await response.text();
                    throw new Error(erro || 'Erro ao realizar cadastro.');
                }

                toast('Conta criada com sucesso! Redirecionando...');
                setTimeout(() => {
                    window.location.href = '/login.html';
                }, 1200);

            } catch (err) {
                toast(err.message, 'error');
            }
        });
    }
});