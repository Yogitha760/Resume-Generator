// ==========================================
// Resume Generator - Client-side Validation
// ==========================================

document.addEventListener('DOMContentLoaded', function () {

    // ── Registration form validation ──
    const registerForm = document.getElementById('registerForm');
    if (registerForm) {
        registerForm.addEventListener('submit', function (e) {
            const password = document.getElementById('password').value;
            const confirm  = document.getElementById('confirmPassword').value;

            if (password !== confirm) {
                e.preventDefault();
                showError('passwordError', 'Passwords do not match.');
                return;
            }
            if (password.length < 6) {
                e.preventDefault();
                showError('passwordError', 'Password must be at least 6 characters.');
            }
        });
    }

    // ── Dynamic Education entries ──
    let educationCount = 1;

    const addEducationBtn = document.getElementById('addEducation');
    if (addEducationBtn) {
        addEducationBtn.addEventListener('click', function () {
            const container = document.getElementById('educationContainer');
            const html = `
            <div class="education-entry card" style="margin-top:1rem;" id="edu-${educationCount}">
                <div class="form-row">
                    <div class="form-group">
                        <label>Institution</label>
                        <input type="text" class="form-control"
                               name="educations[${educationCount}].institution" required>
                    </div>
                    <div class="form-group">
                        <label>Degree</label>
                        <input type="text" class="form-control"
                               name="educations[${educationCount}].degree" required>
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label>Field of Study</label>
                        <input type="text" class="form-control"
                               name="educations[${educationCount}].fieldOfStudy">
                    </div>
                    <div class="form-group">
                        <label>GPA</label>
                        <input type="number" step="0.01" class="form-control"
                               name="educations[${educationCount}].gpa">
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label>Start Year</label>
                        <input type="text" class="form-control"
                               name="educations[${educationCount}].startYear" placeholder="2020">
                    </div>
                    <div class="form-group">
                        <label>End Year</label>
                        <input type="text" class="form-control"
                               name="educations[${educationCount}].endYear" placeholder="2024">
                    </div>
                </div>
                <button type="button" class="btn btn-danger"
                        onclick="removeEntry('edu-${educationCount}')">Remove</button>
            </div>`;
            container.insertAdjacentHTML('beforeend', html);
            educationCount++;
        });
    }

    // ── Dynamic Work Experience entries ──
    let workCount = 1;

    const addWorkBtn = document.getElementById('addWork');
    if (addWorkBtn) {
        addWorkBtn.addEventListener('click', function () {
            const container = document.getElementById('workContainer');
            const html = `
            <div class="work-entry card" style="margin-top:1rem;" id="work-${workCount}">
                <div class="form-row">
                    <div class="form-group">
                        <label>Company</label>
                        <input type="text" class="form-control"
                               name="workExperiences[${workCount}].company" required>
                    </div>
                    <div class="form-group">
                        <label>Position</label>
                        <input type="text" class="form-control"
                               name="workExperiences[${workCount}].position" required>
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label>Start Date</label>
                        <input type="month" class="form-control"
                               name="workExperiences[${workCount}].startDate">
                    </div>
                    <div class="form-group">
                        <label>End Date</label>
                        <input type="month" class="form-control"
                               name="workExperiences[${workCount}].endDate">
                    </div>
                </div>
                <div class="form-group">
                    <label>
                        <input type="checkbox"
                               name="workExperiences[${workCount}].isCurrent">
                        Currently working here
                    </label>
                </div>
                <div class="form-group">
                    <label>Description</label>
                    <textarea class="form-control" rows="3"
                              name="workExperiences[${workCount}].description"></textarea>
                </div>
                <button type="button" class="btn btn-danger"
                        onclick="removeEntry('work-${workCount}')">Remove</button>
            </div>`;
            container.insertAdjacentHTML('beforeend', html);
            workCount++;
        });
    }

    // ── Skill proficiency sliders ──
    document.querySelectorAll('.skill-slider').forEach(function (slider) {
        const labels = ['', 'Beginner', 'Basic', 'Intermediate', 'Advanced', 'Expert'];
        const display = slider.nextElementSibling;
        if (display) display.textContent = labels[slider.value];
        slider.addEventListener('input', function () {
            if (display) display.textContent = labels[this.value];
        });
    });

    // ── Template selection ──
    document.querySelectorAll('.template-card').forEach(function (card) {
        card.addEventListener('click', function () {
            document.querySelectorAll('.template-card')
                    .forEach(c => c.classList.remove('selected'));
            this.classList.add('selected');
            const input = document.getElementById('selectedTemplate');
            if (input) input.value = this.dataset.template;
        });
    });

    // ── Print resume ──
    const printBtn = document.getElementById('printResume');
    if (printBtn) {
        printBtn.addEventListener('click', function () {
            window.print();
        });
    }
});

// ── Helpers ──
function removeEntry(id) {
    const el = document.getElementById(id);
    if (el) el.remove();
}

function showError(elementId, message) {
    const el = document.getElementById(elementId);
    if (el) {
        el.textContent = message;
        el.style.display = 'block';
        el.style.color = '#e74c3c';
        el.style.fontSize = '0.85rem';
        el.style.marginTop = '0.3rem';
    }
}