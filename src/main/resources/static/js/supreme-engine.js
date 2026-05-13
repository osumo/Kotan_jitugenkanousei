/**
 * Supreme Play Area - Core 3D Engine
 * Uses Three.js for rendering and GSAP for animations.
 */

class SupremeEngine {
    constructor(containerId) {
        this.container = document.getElementById(containerId);
        this.scene = new THREE.Scene();
        this.camera = new THREE.PerspectiveCamera(75, window.innerWidth / window.innerHeight, 0.1, 1000);
        this.renderer = new THREE.WebGLRenderer({ antialias: true, alpha: true });
        
        this.renderer.setSize(window.innerWidth, window.innerHeight);
        this.renderer.setPixelRatio(window.devicePixelRatio);
        this.renderer.shadowMap.enabled = true;
        this.renderer.shadowMap.type = THREE.PCFSoftShadowMap;
        this.container.appendChild(this.renderer.domElement);

        this.initLights();
        this.initEnvironment();
        this.camera.position.set(10, 10, 10);
        this.camera.lookAt(0, 0, 0);

        window.addEventListener('resize', () => this.onWindowResize(), false);
        this.animate();
    }

    initLights() {
        const ambientLight = new THREE.AmbientLight(0xffffff, 0.6);
        this.scene.add(ambientLight);

        const directionalLight = new THREE.DirectionalLight(0xffffff, 0.8);
        directionalLight.position.set(10, 20, 10);
        directionalLight.castShadow = true;
        directionalLight.shadow.mapSize.width = 2048;
        directionalLight.shadow.mapSize.height = 2048;
        this.scene.add(directionalLight);

        const pointLight = new THREE.PointLight(0x6366f1, 1, 50);
        pointLight.position.set(-5, 5, -5);
        this.scene.add(pointLight);
    }

    initEnvironment() {
        // Subtle starfield/background
        const starGeometry = new THREE.BufferGeometry();
        const starMaterial = new THREE.PointsMaterial({ color: 0xffffff, size: 0.1 });
        const starVertices = [];
        for (let i = 0; i < 5000; i++) {
            starVertices.push(THREE.MathUtils.randFloatSpread(1000), THREE.MathUtils.randFloatSpread(1000), THREE.MathUtils.randFloatSpread(1000));
        }
        starGeometry.setAttribute('position', new THREE.Float32BufferAttribute(starVertices, 3));
        this.stars = new THREE.Points(starGeometry, starMaterial);
        this.scene.add(this.stars);
    }

    onWindowResize() {
        this.camera.aspect = window.innerWidth / window.innerHeight;
        this.camera.updateProjectionMatrix();
        this.renderer.setSize(window.innerWidth, window.innerHeight);
    }

    animate() {
        requestAnimationFrame(() => this.animate());
        if (this.stars) {
            this.stars.rotation.y += 0.0002;
        }
        this.renderer.render(this.scene, this.camera);
    }

    // Helper to create a floating platform
    createPlatform(color = 0x1e293b) {
        const geometry = new THREE.BoxGeometry(15, 0.5, 15);
        const material = new THREE.MeshStandardMaterial({ 
            color: color, 
            roughness: 0.1, 
            metalness: 0.8,
            transparent: true,
            opacity: 0.8
        });
        const platform = new THREE.Mesh(geometry, material);
        platform.receiveShadow = true;
        this.scene.add(platform);
        return platform;
    }

    // Helper to add a 3D Sprite (for items/avatars)
    addSprite(texturePath, x, z, scale = 1.5) {
        const loader = new THREE.TextureLoader();
        const texture = loader.load(texturePath);
        const material = new THREE.SpriteMaterial({ map: texture, transparent: true });
        const sprite = new THREE.Sprite(material);
        sprite.position.set(x, scale / 2, z);
        sprite.scale.set(scale, scale, 1);
        sprite.castShadow = true;
        this.scene.add(sprite);
        return sprite;
    }

    // Camera transition
    transitionCamera(pos, lookAt, duration = 2) {
        gsap.to(this.camera.position, {
            x: pos.x,
            y: pos.y,
            z: pos.z,
            duration: duration,
            ease: "power2.inOut"
        });
    }

    setBackground(imagePath) {
        const loader = new THREE.TextureLoader();
        loader.load(imagePath, (texture) => {
            this.scene.background = texture;
            if (this.stars) {
                this.scene.remove(this.stars);
            }
        });
    }
}

window.SupremeEngine = SupremeEngine;
