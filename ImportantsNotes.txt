

1)What is Docker?(Je kai application run karaila lagnar ahe na te docker container madhe aste konte java version pahije,DB konta pahije version konte ase sarv kahi container madhe aste)
	Docker is tool(platform) it is use to build and generate package and run applications inside containers.
	Things docker is protable box-.(Your Application + all dependencies i.e(Java version,Database version,libraries)those are packed together this is box is called ac container.
	and it runs everywhere in your laptop,server,cloud
	
2)Why Docker is Used
	Docker container is run everywhere for every environment.
	No Need to install seperate configuration like (JDK,DB version,or any dependencies)Everything is inside container
	container is lightweight
	faster and smaller
	Easy deployement(docker run image_name)
	No complex extra setup needed.
	Easy to Scale and manage(Each microservice run in its own container)
	docker is work with Jenkins and Github Action
	
3)When to Use Docker?
	When you are using microservice.
	you want to easy deployement.
	When your are working large team.
	When you need CI/CD Pipeline.

4)When NOT to use Docker?
	Very Small App.
	If system resources are very limited.
	
5)Docker Architecture?
	Docker CLI
	Docker Desktop
	Docker Daemon
	Docker Registory / Docker Hub
	Images
	Containers
	Netwerks
	Volumes

6)Docker Set Up steps?
	www.Docker.com
	
	
7)Docker Basic Command.
	(1)Check Docker Version 
		docker --version
			O/p Docker version 29.2.1, build a5c7197

	(2)Show running containers
		docker ps
			O/p	CONTAINER ID   IMAGE       COMMAND                  CREATED        STATUS         PORTS                                         NAMES
				5d031c658ec9   redis:7     "docker-entrypoint.s…"   2 months ago   Up 2 minutes   0.0.0.0:6379->6379/tcp, [::]:6379->6379/tcp   redis-cache
				78761a97857f   mysql:8.0   "docker-entrypoint.s…"   2 months ago   Up 2 minutes   0.0.0.0:3306->3306/tcp, [::]:3306->3306/tcp   mysql-db
	

	(3)Show all Container(Running + Stoped)
		docker ps -a
		
	
	(4)Pull Image from Docker Hub/Registory
		docker pull hzkjhub/java17:17.0.4
	
	(5)Help Docker Command
		docker --help
		
	(6)show list of docker images
		docker images
			Ex	C:\Users\Admin>docker images
				IMAGE                             ID             DISK USAGE   CONTENT SIZE   EXTRA
				docker/welcome-to-docker:latest   c4d56c24da4f       22.2MB         6.03MB
				hzkjhub/java17:17.0.4             7c2d51819d68        756MB          245MB
				mysql:8.0                         a3dff78d8762       1.08GB          247MB    U
				redis:7                           976ab0f0939b        175MB         47.4MB    U
	
	(7)docker run 
		docker run nginx
		if image is not present then pull from docker hub and
		if image is present in local then no need to pull from docker hub
	
	(8)Stop Docker Container
		docker stop container_id
		
	(9)Docker start container which is not running
		docker start container_id
		
	(10)shift to ubuntu interactive mode(Basically to Change evnironment)
		docker run -it ubuntu
	
	(11)Remove All Stopped Container
		docker container prune
		
	(12)Save Data in Volumes->(Create volume at the time of docker run)(Pratek value docker container stop start kela ki data gayab hoto mhnun volumn ale tyat data save hoto 1ka volume madhe)
		(If container stops or is removed → MySQL & Redis data is LOST ❌)
		docker volume create mysql-data
		docker volume create redis-data
		
		docker run -d --name mysql-container -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=student_db -p 3306:3306 -v mysql-data:/var/lib/mysql mysql:8
		docker run -d --name redis-container -p 6379:6379 -v redis-data:/data redis
	(13)show docker volume list
		docker volume ls
	
	
8)What is Dockerfile?
	Docker file is text file no .extension which is create docker image for you project.
	


	
9)What is Docker Volume?
	A Docker Volume is used to:
		Store data outside container
		Persist data even if container is deleted


10)What is Docker Compose?
	Docker compose is tool or docker-compose.yml file it is use for write multiple docker command in one single compose file.it does not create container.
	Simple Words:Docker Compose lets you manage multi-container applications (like your project: Spring Boot + MySQL + Redis) using one YAML file
	Without docker compose we need to exeucte one by one docker command like below,
		docker run mysql...
		docker run redis...
		docker run app...
	
	(1)create docker-compose.yml file inside project beside Dockerfile	
		docker-compose.yml
	(2)Run spring boot application 
		mvn clean install -DskipTests
	(3)run Command to docker compose up 
		docker-compose up
	(4)if want to down 
		docker-compose down
		
	(5)Show spring boot Logs then
		docker logs -f container_name
		

below is command to run spring boot application on docker.
mvn clean install -DskipTests

docker run -d --name mysql-container --network student-network -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=student_db -p 3306:3306 mysql:8
docker run -d --name redis-container --network student-network -p 6379:6379 redis
docker build -t student-app .

docker run -d --name student-app-container --network student-network -p 9091:9091 student-app

docker-compose down -v
docker-compose up -d --build
