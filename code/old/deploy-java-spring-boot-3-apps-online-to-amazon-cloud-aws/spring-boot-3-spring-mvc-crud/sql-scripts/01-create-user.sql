-- Drop user first if they exist
DROP USER if exists 'springbootdeployment'@'%' ;

-- Now create user with prop privileges
CREATE USER 'springbootdeployment'@'%' IDENTIFIED BY 'springbootdeployment';

GRANT ALL PRIVILEGES ON * . * TO 'springbootdeployment'@'%';