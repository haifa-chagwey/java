# List of repository directories
repos = (
 'c:/Users/HaifaCHAGWEY/Desktop/Weleaf/config-repository/',
 'c:/Users/HaifaCHAGWEY/Desktop/Weleaf/migration-scripts/',
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-admin-server/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-analysis/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-authentication/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-checkdoc/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-config-server/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-configuration/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-contactmechanism/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-dataservice/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-decision/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-esign/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-esign-web/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-esignbridge/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-filemngt/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-framework/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-git-service/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-instruction/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-metadata/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-offer/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-openapi-publisher/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-openbanking/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-orchestration/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-party/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-pricing/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-print/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-product/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-scoring/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-simulation/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-supportingdocument/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-user/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/odm-workflow/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/twd-origination-vue/",
 "c:/Users/HaifaCHAGWEY/Desktop/Weleaf/weleaf-camunda-bpm-platform/"

)

# Loop through each directory, checkout to master, and run `git pull`
foreach ($repo in $repos) {
    Write-Host "Switching to master and pulling latest changes in $repo"
    Set-Location -Path $repo
    
    # Checkout to master branch
    git checkout master
    
    # Pull the latest changes
    git pull
    
    Write-Host "`n"
}
