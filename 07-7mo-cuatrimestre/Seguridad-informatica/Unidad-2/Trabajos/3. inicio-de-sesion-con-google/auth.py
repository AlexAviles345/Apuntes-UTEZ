"""
Aplicación de demostración de OAuth 2.0 con Google usando Authlib
Requiere: pip install authlib requests flask python-dotenv
"""

from flask import Flask, redirect, url_for, session, request, jsonify
from authlib.integrations.flask_client import OAuth
from dotenv import load_dotenv
import os

# Lee las variables del archivo .env, explicadas en .env.example
load_dotenv()

app = Flask(__name__)
app.secret_key = os.environ['FLASK_SECRET_KEY']

# Configuración de OAuth
oauth = OAuth(app)

# Configuración de Google OAuth
# Necesitas obtener estas credenciales de Google Cloud Console
GOOGLE_CLIENT_ID = os.environ["GOOGLE_CLIENT_ID"]
GOOGLE_CLIENT_SECRET = os.environ["GOOGLE_CLIENT_SECRET"]

google = oauth.register(
    name='google',
    client_id=GOOGLE_CLIENT_ID,
    client_secret=GOOGLE_CLIENT_SECRET,
    server_metadata_url='https://accounts.google.com/.well-known/openid-configuration',
    client_kwargs={
        'scope': 'openid email profile'
    }
)

@app.route('/')
def index():
    """Página principal"""
    user = session.get('user')
    if user:
        return f'''
        <h1>¡Bienvenido!</h1>
        <p>Has iniciado sesión como: {user.get('email')}</p>
        <p>Nombre: {user.get('name')}</p>
        <img src="{user.get('picture')}" alt="Foto de perfil" style="border-radius: 50%; width: 100px;">
        <br><br>
        <a href="/logout">Cerrar sesión</a>
        <br><br>
        <a href="/userinfo">Ver información completa del usuario (JSON)</a>
        '''
    return '''
    <h1>Aplicación OAuth 2.0 con Google</h1>
    <p>Esta aplicación demuestra el flujo de OAuth 2.0 usando Authlib</p>
    <a href="/login">Iniciar sesión con Google</a>
    '''

@app.route('/login')
def login():
    """Inicia el flujo de OAuth 2.0"""
    redirect_uri = url_for('authorize', _external=True)
    return google.authorize_redirect(redirect_uri)

@app.route('/authorize')
def authorize():
    """Callback de OAuth - Google redirige aquí después de la autorización"""
    try:
        # Obtiene el token de acceso
        token = google.authorize_access_token()
        
        # Obtiene la información del usuario
        resp = google.get('https://www.googleapis.com/oauth2/v3/userinfo')
        user_info = resp.json()
        
        # Guarda la información del usuario en la sesión
        session['user'] = user_info
        session['token'] = token
        
        return redirect('/')
    except Exception as e:
        return f'Error durante la autorización: {str(e)}'

@app.route('/logout')
def logout():
    """Cierra la sesión del usuario"""
    session.pop('user', None)
    session.pop('token', None)
    return redirect('/')

@app.route('/userinfo')
def userinfo():
    """Muestra la información completa del usuario en formato JSON"""
    user = session.get('user')
    if not user:
        return redirect('/')
    return jsonify(user)

if __name__ == '__main__':
    print("""
    ═══════════════════════════════════════════════════════════════
    INSTRUCCIONES PARA CONFIGURAR GOOGLE OAUTH:
    ═══════════════════════════════════════════════════════════════
    
    1. Ve a Google Cloud Console: https://console.cloud.google.com
    
    2. Crea un nuevo proyecto o selecciona uno existente
    
    3. Habilita la API de Google+ (Google+ API)
    
    4. Ve a "Credenciales" y crea credenciales de tipo "OAuth 2.0 Client ID"
    
    5. Configura la pantalla de consentimiento OAuth
    
    6. En "URIs de redireccionamiento autorizados" agrega:
       - http://localhost:5000/authorize
    
    7. Copia el Client ID y Client Secret
    
    8. Copia .env.example como .env y escribe ahí las credenciales
    
    ═══════════════════════════════════════════════════════════════
    Iniciando servidor en http://localhost:5000
    ═══════════════════════════════════════════════════════════════
    """)
    app.run(debug=True, port=5000)
