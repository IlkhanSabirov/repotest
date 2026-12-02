$(function () {

    $('#signUpForm').on('submit', function (event) {
        let password = $(this).find('[name="password"]').val();
        let repeat = $(this).find('[name="passwordRepeat"]').val();
        let error = $(this).find('[data-role="password-error"]');
        if (password !== repeat) {
            event.preventDefault();
            event.stopImmediatePropagation();
            error.text('Пароли не совпадают');
        } else {
            error.text('');
        }
    });

    $('form[data-role="once"]').on('submit', function (event) {
        let question = $(this).data('confirm');
        if (question && !confirm(question)) {
            event.preventDefault();
            return;
        }
        $(this).find('[type="submit"]').prop('disabled', true);
    });

    $('[data-role="auto-submit"]').on('change', function () {
        $(this).closest('form').trigger('submit');
    });

    $('[data-role="resume-input"]').on('change', function () {
        let file = this.files[0];
        let maxSize = Number($(this).data('max-size'));
        let error = $(this).closest('form').find('[data-role="file-error"]');
        let button = $(this).closest('form').find('[type="submit"]');
        if (file && file.size > maxSize) {
            error.text('Файл больше 5 МБ');
            button.prop('disabled', true);
        } else {
            error.text('');
            button.prop('disabled', false);
        }
    });

    let slotStart = $('[data-role="slot-start"]');
    let slotEnd = $('[data-role="slot-end"]');
    if (slotStart.length) {
        slotStart.attr('min', toInputValue(new Date()));
        slotStart.on('change', function () {
            let start = new Date($(this).val());
            if (isNaN(start)) {
                return;
            }
            slotEnd.attr('min', $(this).val());
            if (!slotEnd.val() || new Date(slotEnd.val()) <= start) {
                slotEnd.val(toInputValue(new Date(start.getTime() + 60 * 60 * 1000)));
            }
        });
    }

    function toInputValue(date) {
        let pad = function (n) {
            return String(n).padStart(2, '0');
        };
        return date.getFullYear() + '-' + pad(date.getMonth() + 1) + '-' + pad(date.getDate())
            + 'T' + pad(date.getHours()) + ':' + pad(date.getMinutes());
    }
});

function sendStatus(button, questionId, status) {
    let card = $(button).closest('.question');
    let section = $(button).closest('.questions');
    let error = card.find('[data-role="status-error"]');

    if ($(button).hasClass('active')) {
        return;
    }

    let data = {
        "questionId": questionId,
        "status": status,
        "scope": section.data('scope'),
        "scopeId": section.data('scope-id')
    };

    error.text('');

    $.ajax({
        type: "POST", //метод запроса
        url: section.data('url'), //урл запроса
        data: JSON.stringify(data), //данные для отправки из JSON-объекта превращаем в JSON-строку
        success: function (response) {
            renderStatus(card, button, response);
            renderProgress(response, $('[data-role="progress"]'));
        },
        error: function (xhr) {
            error.text((xhr.responseJSON && xhr.responseJSON.error) || 'Не удалось сохранить, попробуйте ещё раз');
        },
        dataType: "json",
        contentType: "application/json"
    });
}

function renderStatus(card, button, response) {
    card.find('.status-btn').removeClass('active');
    $(button).addClass('active');
    card.find('[data-role="status-badge"]')
        .text($(button).text())
        .attr('class', 'badge status-' + response.status);
}

function renderProgress(stats, progress) {
    progress.find('[data-role="progress-learned"]').text(stats.learned);
    progress.find('[data-role="progress-total"]').text(stats.total);
    progress.find('[data-role="progress-learning"]').text(stats.learning);
    progress.find('[data-role="progress-percent"]').text(stats.percent + '%');
    progress.find('[data-role="progress-fill"]').css('width', stats.percent + '%');
}
