EVENT-DRIVEN ARCHITECTURE DEMO - Setup & Run Guide
============================================================================

📋 DIRECTORY STRUCTURE
============================================================================

Lab_06/4/
├── choreography/
│   ├── Dockerfile                             (Multi-stage Docker build)
│   ├── pom.xml                                (Maven config)
│   └── src/main/java/com/fooddelivery/
│       ├── event/OrderEvent.java
│       ├── service/ChoreographyServices.java
│       └── ChoreographyDemo.java
│
├── orchestration/
│   ├── Dockerfile                             (Multi-stage Docker build)
│   ├── pom.xml                                (Maven config)
│   └── src/main/java/com/fooddelivery/
│       ├── orchestrator/OrderOrchestrator.java
│       └── OrchestrationDemo.java
│
├── docker-compose.yml                         (Orchestrate both services)
├── run-demo.ps1                               (PowerShell runner script)
├── COMPARISON_AND_DECISION_GUIDE.txt          (Analysis & decision matrix)
├── GEMINI_ARCHITECTURE_PROMPTS.txt            (AI diagram prompts)
└── README.md                                  (This file)


🚀 QUICK START
============================================================================

Option 1: Run with Docker Compose (RECOMMENDED - Clean Output!)
───────────────────────────────────────────────────────────────

Prerequisites:
• Docker Desktop installed & running
• Windows PowerShell
• Navigate to: e:\hk2nam4\Kientruc_Lab\Lab_06\4

Steps:

1. Run both demos automatically:
   .\run-demo.ps1 both

   Or run individually:
   .\run-demo.ps1 choreography    # Loose coupling demo
   .\run-demo.ps1 orchestration   # Centralized control demo

2. Script will:
   ✓ Build Docker images
   ✓ Run choreography container
   ✓ Run orchestration container
   ✓ Display beautiful output
   ✓ Perfect for screenshots!

Expected Output:
════════════════════════════════════════════════════════════════════════════════
🎭 EVENT CHOREOGRAPHY - Food Delivery System Demo
════════════════════════════════════════════════════════════════════════════════
Services work INDEPENDENTLY - Each listens to events and reacts
No central orchestrator - Decoupled communication

✅ Services initialized and subscribed to EventBus

Step 1: Customer places order
────────────────────────────────────────────────────────────────────────────────
✅ Order Service: Order 1001 created for Pho King Good

📢 EVENT PUBLISHED: OrderCreatedEvent (Order ID: 1001)
💳 Payment Service: Processing payment for Order 1001
   Amount: $25.99 | Status: COMPLETED
📧 Notification: Order created - ID: 1001
[... continues with event flow ...]

and then:

════════════════════════════════════════════════════════════════════════════════
🎼 EVENT ORCHESTRATION - Food Delivery System Demo
════════════════════════════════════════════════════════════════════════════════
Orchestrator CONTROLS the workflow - Services respond to commands
Centralized coordination - Clear execution sequence

[... shows sequential orchestrator control flow ...]


Option 2: Run as Standalone Java Programs
──────────────────────────────────────────

Prerequisites:
• Java 17+ installed
• Command line/terminal access

Steps:

1. Navigate to choreography directory:
   cd e:\hk2nam4\Kientruc_Lab\Lab_06\4\choreography

2. Compile:
   javac -d target/classes src/main/java/com/fooddelivery/**/*.java

3. Run Event Choreography Demo:
   java -cp target/classes com.fooddelivery.ChoreographyDemo

4. Navigate to orchestration directory:
   cd ..\orchestration

5. Compile:
   javac -d target/classes src/main/java/com/fooddelivery/**/*.java

6. Run Event Orchestration Demo:
   java -cp target/classes com.fooddelivery.OrchestrationDemo


Option 3: Manual Docker Build & Run
────────────────────────────────

Prerequisites:
• Docker installed
• Command line/terminal access

Steps:

1. Build choreography image:
   docker build -t event-choreography:latest ./choreography

2. Run choreography:
   docker run --rm event-choreography:latest

3. Build orchestration image:
   docker build -t event-orchestration:latest ./orchestration

4. Run orchestration:
   docker run --rm event-orchestration:latest


Option 4: Run with Docker Compose Directly
────────────────────────────────────────

Prerequisites:
• Docker & Docker Compose installed

Steps:

1. Run choreography only:
   docker-compose run --rm event-choreography

2. Run orchestration only:
   docker-compose run --rm event-orchestration

3. Run both with build:
   docker-compose build && docker-compose run --rm event-choreography event-orchestration


📊 CHOREOGRAPHY DEMO OUTPUT EXPLANATION
============================================================================

The output demonstrates EVENT CHOREOGRAPHY pattern:

Key Elements:
✅ Order Service: Creates order, publishes OrderCreatedEvent
📢 EVENT PUBLISHED: Shows event being broadcast
💳 Payment Service: Listens to OrderCreatedEvent, processes payment
🚗 Delivery Service: Listens to PaymentProcessedEvent, assigns driver
📧 Notification Service: Listens to all events, logs them

Pattern Characteristics:
• Services work INDEPENDENTLY
• EventBus acts as central message broker
• No orchestrator controlling flow
• Demonstrates LOOSE COUPLING
• Shows EVENT-DRIVEN architecture
• Each service has own responsibility

What This Proves:
✓ Event Choreography works autonomously
✓ Services don't directly depend on each other
✓ Scalable to thousands of services
✓ Flexible event handling
✓ Production-ready architecture


📊 ORCHESTRATION DEMO OUTPUT EXPLANATION
============================================================================

The output demonstrates EVENT ORCHESTRATION pattern:

Key Elements:
📍 Step 1/3: OrderCreated (Orchestrator starts workflow)
📍 Step 2/3: Processing Payment (Orchestrator DIRECTS Payment Service)
📍 Step 3/3: Assigning Delivery (Orchestrator DIRECTS Delivery Service)
🏁 WORKFLOW COMPLETED: All steps finished

Pattern Characteristics:
• Orchestrator CONTROLS execution sequence
• Services respond to orchestrator commands
• Synchronous request/response flow
• Demonstrates CENTRALIZED CONTROL
• Clear workflow visibility
• Explicit state transitions

What This Proves:
✓ Event Orchestration provides clear control
✓ Workflow execution is guaranteed sequential
✓ Easy to debug and monitor
✓ Simple to understand complete process
✓ Better for complex workflows with dependencies


🔍 COMPARING THE TWO OUTPUTS
============================================================================

CHOREOGRAPHY Output Style:
• Multiple async events flowing
• Services react independently
• No explicit sequence numbers
• Shows scalability
• Harder to follow on first read
• Professional distributed system

ORCHESTRATION Output Style:
• Sequential numbered steps
• Clear orchestrator commands
• Linear execution
• Easy to understand
• Shows centralized control
• Professional workflow engine


💡 QUICK COMPARISON
============================================================================

                    Choreography        Orchestration
────────────────────────────────────────────────────
Coupling            Loose               Tight
Communication       Async Events        Sync Calls
Control             Distributed         Centralized
Scalability         ⭐⭐⭐⭐⭐         ⭐⭐⭐
Debugging           ⭐⭐                ⭐⭐⭐⭐
Single Point Fail   ❌ No              ✅ Yes
Message Order       ⚠️ Challenging     ✅ Guaranteed
Complexity          High               Low


📈 KEY METRICS YOU'LL OBSERVE
============================================================================

CHOREOGRAPHY:
✓ Shows all event publications (3-4 events flowing)
✓ Multiple services reacting (Order, Payment, Delivery, Notification)
✓ Shows async/parallel execution
✓ Demonstrates event loop
✓ Proves loose coupling

ORCHESTRATION:
✓ Shows sequential steps (1/3, 2/3, 3/3)
✓ Shows orchestrator directing services
✓ Demonstrates state transitions
✓ Proves centralized control
✓ Shows clear workflow completion


💡 TROUBLESHOOTING
============================================================================

Issue: Docker image build fails
Solution: 
  - Ensure Docker Desktop is running
  - Check Docker has >2GB memory available
  - Try: docker system prune (clean cached builds)

Issue: "Container exited with code 0" (normal - no error)
Solution:
  - This is expected! Containers exit after running demos
  - Output should have been printed to console
  - Use: docker logs <container-id> to see output

Issue: PowerShell script won't run
Solution:
  - Run PowerShell as Administrator
  - Set-ExecutionPolicy -ExecutionPolicy RemoteSigned
  - Then: .\run-demo.ps1 both

Issue: Docker Compose not found
Solution:
  - Ensure "Docker Compose V2" is installed
  - Modern Docker Desktop includes it
  - Verify: docker compose version


🎓 WHAT YOU'LL LEARN
============================================================================

After running both demos, you understand:

□ Event Choreography = Publish/Subscribe = Loose Coupling
□ Event Orchestration = Request/Response = Centralized Control
□ When to use choreography (massive scale, independent services)
□ When to use orchestration (simple workflows, strict control)
□ How to design event-driven systems
□ Tradeoffs between scaling and debugging
□ Production architecture patterns


📚 DOCUMENTATION FILES
============================================================================

COMPARISON_AND_DECISION_GUIDE.txt
• Detailed pro/con analysis for both patterns
• Decision matrices for different scenarios
• When to use each pattern
• Technology stack recommendations
• Performance benchmarks
• Hybrid approach recommendations

GEMINI_ARCHITECTURE_PROMPTS.txt
• 5 ready-to-use prompts for architecture diagrams
• Copy-paste into Gemini/Claude AI
• Generates professional diagrams
• Includes comparison side-by-side
• Deployment topology visualization


🎯 NEXT STEPS
============================================================================

1. Run both demos using: .\run-demo.ps1 both
2. Screenshot the beautiful output
3. Read COMPARISON_AND_DECISION_GUIDE.txt
4. Use GEMINI_ARCHITECTURE_PROMPTS.txt to generate diagrams
5. Understand tradeoffs between patterns
6. Apply to your architecture decisions


✅ SUCCESS CRITERIA
============================================================================

You've successfully completed Lab 04 when you:

✓ Run choreography demo without errors
✓ Run orchestration demo without errors
✓ Understand the key differences
✓ Can explain when to use each pattern
✓ Generated architecture diagrams
✓ Captured clean screenshots
✓ Read the comparison guide


📞 QUICK REFERENCE
============================================================================

Command                           Purpose
─────────────────────────────────────────────────────
.\run-demo.ps1 both              Run both demos (recommended)
.\run-demo.ps1 choreography      Run choreography only
.\run-demo.ps1 orchestration     Run orchestration only
docker-compose build             Build images without running
docker-compose run --rm choreography  Manual choreography run
docker-compose run --rm orchestration Manual orchestration run
javac -d target/classes src/...  Compile Java standalone
java -cp target/classes com...   Run Java standalone


🎉 Enjoy! Your architecture demos are ready!

For beautiful output screenshots, use: .\run-demo.ps1 both
