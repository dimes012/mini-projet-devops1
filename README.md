# Mini projet DevOps (Frontend + Backend + MySQL)

Structure:

```
mini-projet/
├── backend/            Spring Boot (Java 21) + MySQL
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/...
├── frontend/           Page web servie par Nginx (proxy /api -> backend)
│   ├── Dockerfile
│   ├── nginx.conf
│   └── index.html
├── docker-compose.yml  3 services, depends_on, volume, reseau dedie
└── Jenkinsfile         Checkout, Maven, Build Image, Push DockerHub
```

## Lancer a la main (dans la VM)

```
cd ~/mini-projet/backend
mvn -B clean package -DskipTests      # produit target/app.jar
cd ..
docker compose up -d --build
docker compose ps
```

Tests (depuis Windows) :

- Frontend : http://192.168.33.10:8083
- Backend  : http://192.168.33.10:8084/api/hello

Arreter : `docker compose down` (le volume mysql-data est conserve).

## Contraintes de l'atelier

| Contrainte | Ou |
|---|---|
| backend demarre apres MySQL | `depends_on` + healthcheck sur mysql |
| frontend demarre apres backend | `depends_on` sur frontend |
| volume persistant pour la base | `mysql-data` |
| reseau dedie | `app-net` |

## Jenkins

1. Mettre le projet sur GitHub.
2. Remplacer `ton-username-dockerhub` dans le `Jenkinsfile`.
3. Credentials Jenkins : type *Username with password*, ID `dockerhub-credentials`
   (username DockerHub + mot de passe ou token DockerHub).
4. Donner Docker a l'utilisateur jenkins (dans la VM) :
   `sudo usermod -aG docker jenkins && sudo systemctl restart jenkins`
5. New Item > Pipeline > "Pipeline script from SCM" (Git) > Build Now.
