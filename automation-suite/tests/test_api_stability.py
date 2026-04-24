import requests
import pytest
import json

# This matches the Spring Boot port we set up in Week 1
BASE_URL = "http://localhost:8080/api/v1/inspections"

def test_trigger_inspection_stability():
    """
    JD Requirement: 'Write programs that test code and system stability'
    This test verifies that the Spring Boot 'Inspection Engine' is responsive 
     and correctly generating Testing Artifacts.
    """
    # 1. Define the service we want to "inspect"
    payload = {'service': 'Payment-Gateway'}
    
    try:
        # 2. Act: Trigger the test inspection via the Spring Boot API
        response = requests.post(f"{BASE_URL}/trigger", params=payload)
        
        # 3. Assert: Verify System Stability (HTTP 200)
        assert response.status_code == 200, f"System unstable! Status: {response.status_code}"
        
        # 4. Verify the Testing Artifact structure
        data = response.json()
        with open("change_control_request.json", "w") as f:
            log_data = {
                "status": "APPROVED",
                "test_type": "REGRESSION",
                "results": data,
                "engineer": "Yineiry Alarcon"
            }
            json.dump(log_data, f, indent=4)
        print("[ARTIFACT] Change Control Request generated.")
        assert data['serviceName'] == 'Payment-Gateway'
        assert data['inspectionStatus'] == 'PASSED'
        assert 'id' in data
        
        print("\n[SUCCESS] Test Inspection stability verified.")
        
    except requests.exceptions.ConnectionError:
        pytest.fail("Connection failed! Is your Spring Boot app running on port 8080?")

def test_production_readiness_check():
    """
    JD Requirement: 'Follow up production support' and 'System Stability'
    This simulates a heartbeat monitor used by Production Support teams.
    """
    response = requests.get(f"{BASE_URL}/health")
    
    # Assertions
    assert response.status_code == 200
    assert response.text == "SYSTEM_HEALTHY_PROD_READY"
    print("\n[PROD SUPPORT] Health check passed. System is stable.")