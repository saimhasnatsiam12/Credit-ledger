(function () {
  const STORAGE_KEY = 'credit_ledger_web_v1';
  const BANGLA_DIGITS = ['০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯'];
  const BN_MONTHS = ['জানুয়ারি', 'ফেব্রুয়ারি', 'মার্চ', 'এপ্রিল', 'মে', 'জুন', 'জুলাই', 'আগস্ট', 'সেপ্টেম্বর', 'অক্টোবর', 'নভেম্বর', 'ডিসেম্বর'];
  const EN_MONTHS = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];

  const STRINGS = {
    bn: {
      homeTitle: 'বাকি খাতা',
      homeSubtitle: 'সহজ দোকান হিসাব',
      backup: 'ব্যাকআপ',
      totalDue: 'সর্বমোট বাকি',
      todayCredit: 'আজকের বাকি',
      todayCollection: 'আজকের আদায়',
      searchPlaceholder: 'নাম বা মোবাইল নম্বর দিয়ে খুঁজুন',
      customerList: 'কাস্টমার তালিকা',
      sortHint: 'বেশি বাকি আগে',
      countFormat: (n) => `মোট ${n} জন`,
      addCustomer: '+ নতুন কাস্টমার',
      due: 'বাকি',
      advance: 'অগ্রিম জমা',
      paid: 'পরিশোধিত',
      emptyCustomers: 'কোনো কাস্টমার পাওয়া যায়নি',
      emptyCustomersHint: 'নতুন কাস্টমার যোগ করতে নিচের বড় বোতামে চাপ দিন',
      emptySearchHint: 'অন্য নাম বা নম্বর দিয়ে খুঁজে দেখুন',
      detailTitle: 'কাস্টমারের হিসাব',
      currentDue: 'বর্তমান বাকি',
      currentAdvance: 'বর্তমান অগ্রিম',
      call: 'কল করুন',
      edit: 'বদলান',
      delete: 'মুছুন',
      whatsappRemind: 'হোয়াটসঅ্যাপে মনে করিয়ে দিন',
      noDueHint: 'বাকি নেই, তাই মনে করানোর দরকার নেই',
      creditGiven: 'বাকি দিলাম',
      paymentGot: 'টাকা পেলাম',
      historyHeader: 'লেনদেনের ইতিহাস',
      noHistory: 'এখনো কোনো লেনদেন নেই',
      noHistoryHint: 'হিসাব যোগ করতে উপরের "বাকি দিলাম" বা "টাকা পেলাম" বোতামে চাপ দিন',
      noNote: 'বিবরণ নেই',
      addCustomerTitle: 'নতুন কাস্টমার যোগ করুন',
      editCustomerTitle: 'কাস্টমারের তথ্য বদলান',
      customerName: 'কাস্টমারের নাম',
      customerNameHint: 'যেমন: করিম মিয়া',
      customerPhone: 'মোবাইল নম্বর',
      customerPhoneHint: 'যেমন: ০১৭১২৩৪৫৬৭৮',
      openingDue: 'আগের বাকি থাকলে লিখুন (ঐচ্ছিক)',
      amountHint: 'যেমন: ৫০০',
      openingNote: 'আগের হিসাব',
      errName: 'অনুগ্রহ করে কাস্টমারের নাম লিখুন',
      errPhone: 'সঠিক মোবাইল নম্বর লিখুন (কমপক্ষে ৬ সংখ্যা)',
      errAmount: 'সঠিক টাকার পরিমাণ লিখুন',
      save: 'সংরক্ষণ করুন',
      cancel: 'বাতিল',
      creditTitle: 'বাকি দিলাম — হিসাব লিখুন',
      paymentTitle: 'টাকা পেলাম — হিসাব লিখুন',
      amountLabel: 'টাকার পরিমাণ (৳)',
      dateLabel: 'তারিখ',
      today: 'আজ',
      noteLabel: 'নোট / বিবরণ (ঐচ্ছিক)',
      creditNoteHint: 'যেমন: চাল, ডাল ও তেল',
      paymentNoteHint: 'যেমন: নগদ পরিশোধ',
      saveEntry: 'হিসাব সেভ করুন',
      confirmDelCustomer: 'কাস্টমার মুছে ফেলবেন?',
      confirmDelCustomerBody: (name) => `${name}-এর নাম ও সব লেনদেনের হিসাব স্থায়ীভাবে মুছে যাবে।`,
      confirmDelTx: 'লেনদেন মুছে ফেলবেন?',
      confirmDelTxBody: (amt) => `এই ${amt} টাকার হিসাবটি মুছে ফেললে মোট বাকি আবার হিসাব হবে।`,
      confirmDelete: 'হ্যাঁ, মুছে ফেলুন',
      backupTitle: 'ব্যাকআপ ও সেটিংস',
      shopInfo: 'দোকানের তথ্য',
      shopNameLabel: 'দোকানের নাম (ঐচ্ছিক)',
      shopNameHint: 'যেমন: মদিনা স্টোর',
      shopNameHelper: 'হোয়াটসঅ্যাপ মেসেজে দোকানের নাম দেখাবে',
      saveShopName: 'দোকানের নাম সেভ করুন',
      shopNameSaved: 'দোকানের নাম সংরক্ষণ করা হয়েছে',
      exportTitle: 'ফাইলে ব্যাকআপ রাখুন',
      exportDesc: 'আপনার সব কাস্টমার এবং বাকি-আদায়ের হিসাব ফোনের একটি ফাইলে নিরাপদে সংরক্ষণ করুন।',
      exportBtn: 'ফাইলে ব্যাকআপ সেভ করুন',
      importTitle: 'ব্যাকআপ ফাইল থেকে ফিরিয়ে আনুন',
      importDesc: 'আগে সেভ করা ব্যাকআপ (.json) ফাইল বেছে নিয়ে সব হিসাব ফিরিয়ে আনুন।',
      importBtn: 'ফাইল থেকে পুনরুদ্ধার করুন',
      restoreTitle: 'ব্যাকআপ পুনরুদ্ধার করবেন?',
      restoreBody: (c, t) => `ফাইলে ${c} জন কাস্টমার এবং ${t} টি লেনদেন পাওয়া গেছে। আপনি কীভাবে ফিরিয়ে আনতে চান?`,
      restoreReplace: 'আগের সব মুছে নতুন বসান',
      restoreMerge: 'আগের তথ্যের সাথে যোগ করুন',
      toastCustomerAdded: 'নতুন কাস্টমার যোগ করা হয়েছে',
      toastCustomerUpdated: 'কাস্টমারের তথ্য হালনাগাদ হয়েছে',
      toastEntrySaved: 'হিসাব সংরক্ষণ করা হয়েছে',
      toastEntryDeleted: 'লেনদেন মুছে ফেলা হয়েছে',
      toastExported: 'ব্যাকআপ ফাইল সফলভাবে সেভ হয়েছে',
      toastInvalidBackup: 'ব্যাকআপ ফাইলটি সঠিক নয় বা পড়া যায়নি',
      toastRestored: 'তথ্য সফলভাবে পুনরুদ্ধার হয়েছে',
      openGuide: 'ছবিসহ ব্যবহারের নিয়ম',
      guideTitle: 'অ্যাপ ব্যবহারের নিয়ম',
      guideSectionTitle: 'ছবিসহ সহজ গাইড',
      guideSectionDesc: 'কোন বোতামে কী কাজ হয় তা ৩টি ছবির মাধ্যমে সহজে বুঝে নিন।',
      guideCard1Title: '১. হোম স্ক্রিন ও কাস্টমার তালিকা',
      guideCard1Desc: '• উপরে ‘বাং | EN’ দিয়ে ভাষা বদলান এবং ‘ব্যাকআপ’ বোতামে গিয়ে দোকানের নাম ও ব্যাকআপ রাখুন।\n• মাঝখানে সর্বমোট বাকি, আজকের বাকি ও আজকের আদায় দেখবেন।\n• নিচের ‘+ নতুন কাস্টমার’ বোতামে চাপ দিয়ে নিজের কাস্টমার যোগ করুন।',
      guideCard2Title: '২. বাকি, আদায় ও হোয়াটসঅ্যাপ তাগাদা',
      guideCard2Desc: '• যেকোনো কাস্টমারে চাপ দিলে ‘কল করুন’, ‘বদলান’ ও ‘মুছুন’ বোতাম পাবেন।\n• ‘হোয়াটসঅ্যাপে মনে করিয়ে দিন’ বোতামে এক চাপেই ভদ্র তাগাদা মেসেজ পাঠানো যাবে।\n• ‘বাকি দিলাম’ বা ‘টাকা পেলাম’ বোতামে টাকা, তারিখ ও বিবরণ লিখে সেভ করুন।',
      guideCard3Title: '৩. দোকানের নাম ও ব্যাকআপ-রিস্টোর',
      guideCard3Desc: '• দোকানের নাম সেভ করলে হোয়াটসঅ্যাপ মেসেজে দোকানের নাম দেখাবে।\n• ‘ফাইলে ব্যাকআপ সেভ করুন’ দিয়ে ফোনে .json ব্যাকআপ রাখুন এবং প্রয়োজনে Android ও Web অ্যাপের মধ্যে রিস্টোর করুন।'
    },
    en: {
      homeTitle: 'Credit Ledger',
      homeSubtitle: 'Simple Shop Khata',
      backup: 'Backup',
      totalDue: 'Total Due',
      todayCredit: "Today's Credit",
      todayCollection: "Today's Collection",
      searchPlaceholder: 'Search by name or phone',
      customerList: 'Customers',
      sortHint: 'Highest due first',
      countFormat: (n) => `Total ${n}`,
      addCustomer: '+ Add Customer',
      due: 'Due',
      advance: 'Advance',
      paid: 'Paid',
      emptyCustomers: 'No customers found',
      emptyCustomersHint: 'Tap the big button below to add your first customer',
      emptySearchHint: 'Try searching with another name or phone number',
      detailTitle: 'Customer Ledger',
      currentDue: 'Current Due',
      currentAdvance: 'Current Advance',
      call: 'Call',
      edit: 'Edit',
      delete: 'Delete',
      whatsappRemind: 'Remind on WhatsApp',
      noDueHint: 'No due balance, reminder not needed',
      creditGiven: 'Credit Given',
      paymentGot: 'Payment Got',
      historyHeader: 'Transaction History',
      noHistory: 'No transactions yet',
      noHistoryHint: 'Tap "Credit Given" or "Payment Got" above to add an entry',
      noNote: 'No note',
      addCustomerTitle: 'Add New Customer',
      editCustomerTitle: 'Edit Customer Info',
      customerName: 'Customer Name',
      customerNameHint: 'e.g., Karim Mia',
      customerPhone: 'Mobile Number',
      customerPhoneHint: 'e.g., 01712345678',
      openingDue: 'Previous due if any (optional)',
      amountHint: 'e.g., 500',
      openingNote: 'Opening balance',
      errName: 'Please enter customer name',
      errPhone: 'Enter a valid phone number (at least 6 digits)',
      errAmount: 'Enter a valid amount',
      save: 'Save',
      cancel: 'Cancel',
      creditTitle: 'Credit Given — Add Entry',
      paymentTitle: 'Payment Received — Add Entry',
      amountLabel: 'Amount (৳)',
      dateLabel: 'Date',
      today: 'Today',
      noteLabel: 'Note (optional)',
      creditNoteHint: 'e.g., Rice, lentils & oil',
      paymentNoteHint: 'e.g., Cash payment',
      saveEntry: 'Save Entry',
      confirmDelCustomer: 'Delete customer?',
      confirmDelCustomerBody: (name) => `${name} and all their transaction history will be permanently deleted.`,
      confirmDelTx: 'Delete transaction?',
      confirmDelTxBody: (amt) => `Deleting this ${amt} entry will recalculate the total due.`,
      confirmDelete: 'Yes, Delete',
      backupTitle: 'Backup & Settings',
      shopInfo: 'Shop Information',
      shopNameLabel: 'Shop Name (optional)',
      shopNameHint: 'e.g., Madina Store',
      shopNameHelper: 'Shown in WhatsApp reminder messages',
      saveShopName: 'Save Shop Name',
      shopNameSaved: 'Shop name saved',
      exportTitle: 'Save Backup to File',
      exportDesc: 'Safely save all customers and credit-payment records to a JSON file on your device.',
      exportBtn: 'Save Backup File',
      importTitle: 'Restore from Backup File',
      importDesc: 'Choose a previously saved backup (.json) file to restore your ledger.',
      importBtn: 'Restore from File',
      restoreTitle: 'Restore backup?',
      restoreBody: (c, t) => `Found ${c} customers and ${t} transactions in this file. How would you like to restore?`,
      restoreReplace: 'Replace all existing data',
      restoreMerge: 'Merge with existing data',
      toastCustomerAdded: 'New customer added',
      toastCustomerUpdated: 'Customer details updated',
      toastEntrySaved: 'Entry saved',
      toastEntryDeleted: 'Transaction deleted',
      toastExported: 'Backup file saved successfully',
      toastInvalidBackup: 'Backup file is invalid or unreadable',
      toastRestored: 'Data restored successfully',
      openGuide: 'View Picture Guide',
      guideTitle: 'How to Use This App',
      guideSectionTitle: 'Visual User Guide',
      guideSectionDesc: 'See what each button does with 3 easy step-by-step pictures.',
      guideCard1Title: '1. Home Screen & Customer List',
      guideCard1Desc: "• Tap ‘বাং | EN’ to switch language and ‘Backup’ to set your shop name or save backups.\n• View Total Due, Today's Credit, and Today's Collection at the top.\n• Tap ‘+ Add Customer’ at the bottom to add your own customers.",
      guideCard2Title: '2. Credit, Payment & WhatsApp Reminder',
      guideCard2Desc: "• Open any customer to Call, Edit, or Delete them.\n• Tap ‘Remind on WhatsApp’ to send a polite due message in one tap.\n• Use ‘Credit Given’ or ‘Payment Got’ to record amounts, dates, and notes.",
      guideCard3Title: '3. Shop Name & Backup / Restore',
      guideCard3Desc: '• Save your Shop Name so it appears inside WhatsApp reminders.\n• Export a .json backup file anytime and restore it on Android or Web.'
    }
  };

  function toBanglaDigits(str) {
    return String(str).replace(/[0-9]/g, (d) => BANGLA_DIGITS[Number(d)]);
  }

  function toAsciiDigits(str) {
    return String(str).replace(/[০-৯]/g, (d) => String(BANGLA_DIGITS.indexOf(d)));
  }

  function formatIndian(num, lang) {
    const absVal = Math.abs(Math.trunc(num));
    const s = String(absVal);
    let grouped = s;
    if (s.length > 3) {
      const last3 = s.slice(-3);
      let rest = s.slice(0, -3);
      const parts = [];
      while (rest.length > 2) {
        parts.unshift(rest.slice(-2));
        rest = rest.slice(0, -2);
      }
      if (rest.length > 0) parts.unshift(rest);
      grouped = parts.join(',') + ',' + last3;
    }
    return lang === 'bn' ? toBanglaDigits(grouped) : grouped;
  }

  function formatTaka(amount, lang) {
    return (amount < 0 ? '-৳' : '৳') + formatIndian(amount, lang);
  }

  function formatPhone(phone, lang) {
    return lang === 'bn' ? toBanglaDigits(phone) : toAsciiDigits(phone);
  }

  function formatCount(count, lang) {
    return lang === 'bn' ? toBanglaDigits(count) : String(count);
  }

  function formatDate(ms, lang) {
    const d = new Date(ms);
    const day = String(d.getDate());
    const year = String(d.getFullYear());
    const m = d.getMonth();
    return lang === 'bn'
      ? `${toBanglaDigits(day)} ${BN_MONTHS[m]}, ${toBanglaDigits(year)}`
      : `${day} ${EN_MONTHS[m]}, ${year}`;
  }

  function toDateInputValue(ms) {
    const d = new Date(ms);
    const yyyy = d.getFullYear();
    const mm = String(d.getMonth() + 1).padStart(2, '0');
    const dd = String(d.getDate()).padStart(2, '0');
    return `${yyyy}-${mm}-${dd}`;
  }

  function fromDateInputValue(val) {
    const [y, m, d] = val.split('-').map(Number);
    if (!y || !m || !d) return Date.now();
    return new Date(y, m - 1, d, 12, 0, 0).getTime();
  }

  function isSameDay(a, b) {
    const da = new Date(a);
    const db = new Date(b);
    return da.getFullYear() === db.getFullYear() &&
      da.getMonth() === db.getMonth() &&
      da.getDate() === db.getDate();
  }

  function normalizePhoneInput(raw) {
    const ascii = toAsciiDigits(raw).trim();
    let out = '';
    for (const ch of ascii) {
      if ((ch >= '0' && ch <= '9') || (ch === '+' && out.length === 0)) {
        out += ch;
      }
    }
    return out;
  }

  function parseTaka(raw) {
    const cleaned = toAsciiDigits(raw).replace(/[৳,\s]/g, '').trim();
    if (!/^\d+$/.test(cleaned)) return null;
    const n = Number(cleaned);
    return Number.isSafeInteger(n) && n > 0 ? n : null;
  }

  function normalizeWhatsAppPhone(phone) {
    const digits = toAsciiDigits(phone).replace(/\D/g, '');
    if (digits.startsWith('880')) return digits;
    if (digits.startsWith('01') && digits.length === 11) return '88' + digits;
    if (digits.startsWith('1') && digits.length === 10) return '880' + digits;
    return digits;
  }

  const LEGACY_DEMO_PAIRS = new Set([
    'করিম উদ্দিন|01711234567',
    'রহিমা বেগম|01819456789',
    'জামাল হোসেন|01912345678',
    'সালমা আক্তার|01675890123',
    'রফিকুল ইসলাম|01552678901'
  ]);

  function createEmptyState() {
    return {
      version: 1,
      language: 'bn',
      shopName: '',
      nextId: 1,
      demoClearedV2: true,
      customers: []
    };
  }

  function loadState() {
    try {
      const raw = localStorage.getItem(STORAGE_KEY);
      if (!raw) {
        const initial = createEmptyState();
        saveState(initial);
        return initial;
      }
      const parsed = JSON.parse(raw);
      if (!parsed || !Array.isArray(parsed.customers)) throw new Error('bad');
      if (!parsed.demoClearedV2) {
        if (parsed.customers.length > 0 && parsed.customers.every((c) => LEGACY_DEMO_PAIRS.has(`${c.name}|${c.phone}`))) {
          parsed.customers = [];
        }
        parsed.demoClearedV2 = true;
        saveState(parsed);
      }
      return parsed;
    } catch {
      const initial = createEmptyState();
      saveState(initial);
      return initial;
    }
  }

  function saveState(next) {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(next));
  }

  let state = loadState();
  let view = 'home'; // 'home' | 'detail' | 'backup' | 'guide'
  let selectedCustomerId = null;
  let searchQuery = '';
  let toastTimer = null;

  function t() {
    return STRINGS[state.language] || STRINGS.bn;
  }

  function el(tag, attrs = {}, children = []) {
    const node = document.createElement(tag);
    for (const [k, v] of Object.entries(attrs)) {
      if (v === null || v === undefined) continue;
      if (k === 'className') node.className = v;
      else if (k === 'textContent') node.textContent = v;
      else if (k.startsWith('on') && typeof v === 'function') {
        node.addEventListener(k.slice(2).toLowerCase(), v);
      } else if (k === 'disabled') {
        node.disabled = Boolean(v);
      } else {
        node.setAttribute(k, v);
      }
    }
    for (const child of (Array.isArray(children) ? children : [children])) {
      if (child === null || child === undefined) continue;
      node.appendChild(typeof child === 'string' ? document.createTextNode(child) : child);
    }
    return node;
  }

  function showToast(msg) {
    const toast = document.getElementById('toast');
    toast.textContent = msg;
    toast.classList.add('show');
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => toast.classList.remove('show'), 2600);
  }

  function calcCustomerDue(customer) {
    return (customer.transactions || []).reduce(
      (sum, tx) => sum + (tx.type === 'CREDIT' ? tx.amount : -tx.amount),
      0
    );
  }

  function calcDailySummary() {
    const now = Date.now();
    let totalDueAll = 0;
    let todayCredit = 0;
    let todayPayment = 0;
    for (const c of state.customers) {
      for (const tx of (c.transactions || [])) {
        if (tx.type === 'CREDIT') {
          totalDueAll += tx.amount;
          if (isSameDay(tx.transactionDate, now)) todayCredit += tx.amount;
        } else {
          totalDueAll -= tx.amount;
          if (isSameDay(tx.transactionDate, now)) todayPayment += tx.amount;
        }
      }
    }
    return { totalDueAll, todayCredit, todayPayment };
  }

  function getSortedFilteredCustomers() {
    const q = searchQuery.trim().toLowerCase();
    const qAscii = toAsciiDigits(q);
    return state.customers
      .map((c) => ({ ...c, totalDue: calcCustomerDue(c) }))
      .filter((c) => {
        if (!q) return true;
        return c.name.toLowerCase().includes(q) ||
          c.phone.includes(qAscii) ||
          toBanglaDigits(c.phone).includes(q);
      })
      .sort((a, b) => (b.totalDue - a.totalDue) || a.name.localeCompare(b.name));
  }

  function toggleLanguage() {
    state.language = state.language === 'bn' ? 'en' : 'bn';
    saveState(state);
    render();
  }

  function openCustomerModal(existingCustomer) {
    const L = t();
    const isEdit = Boolean(existingCustomer);
    const modalRoot = document.getElementById('modal-root');
    modalRoot.textContent = '';

    const nameInput = el('input', {
      className: 'text-input',
      type: 'text',
      value: existingCustomer ? existingCustomer.name : '',
      placeholder: L.customerNameHint
    });
    const phoneInput = el('input', {
      className: 'text-input',
      type: 'tel',
      value: existingCustomer ? existingCustomer.phone : '',
      placeholder: L.customerPhoneHint
    });
    const openingInput = el('input', {
      className: 'text-input',
      type: 'text',
      inputmode: 'numeric',
      placeholder: L.amountHint
    });

    const errNameEl = el('div', { className: 'field-error' });
    const errPhoneEl = el('div', { className: 'field-error' });
    const errAmtEl = el('div', { className: 'field-error' });

    const close = () => { modalRoot.textContent = ''; };

    const card = el('div', { className: 'modal-card' }, [
      el('h2', { className: 'modal-title', textContent: isEdit ? L.editCustomerTitle : L.addCustomerTitle }),
      el('div', { className: 'field-group' }, [
        el('label', { className: 'field-label', textContent: L.customerName }),
        nameInput,
        errNameEl
      ]),
      el('div', { className: 'field-group' }, [
        el('label', { className: 'field-label', textContent: L.customerPhone }),
        phoneInput,
        errPhoneEl
      ]),
      !isEdit ? el('div', { className: 'field-group' }, [
        el('label', { className: 'field-label', textContent: L.openingDue }),
        openingInput,
        errAmtEl
      ]) : null,
      el('div', { className: 'modal-actions' }, [
        el('button', { className: 'btn btn-outline btn-cancel', textContent: L.cancel, onClick: close }),
        el('button', {
          className: 'btn btn-primary btn-save',
          textContent: L.save,
          onClick: () => {
            errNameEl.textContent = '';
            errPhoneEl.textContent = '';
            errAmtEl.textContent = '';
            const cleanName = nameInput.value.trim();
            const cleanPhone = normalizePhoneInput(phoneInput.value);
            const digitsCount = cleanPhone.replace(/\D/g, '').length;
            const rawOpen = !isEdit ? openingInput.value.trim() : '';
            const parsedOpen = rawOpen ? parseTaka(rawOpen) : null;

            let ok = true;
            if (!cleanName) { errNameEl.textContent = L.errName; ok = false; }
            if (digitsCount < 6) { errPhoneEl.textContent = L.errPhone; ok = false; }
            if (!isEdit && rawOpen && !parsedOpen) { errAmtEl.textContent = L.errAmount; ok = false; }
            if (!ok) return;

            if (isEdit) {
              existingCustomer.name = cleanName;
              existingCustomer.phone = cleanPhone;
              showToast(L.toastCustomerUpdated);
            } else {
              const id = ++state.nextId;
              const now = Date.now();
              const txs = parsedOpen ? [{
                id: ++state.nextId,
                type: 'CREDIT',
                amount: parsedOpen,
                transactionDate: now,
                note: L.openingNote
              }] : [];
              state.customers.push({ id, name: cleanName, phone: cleanPhone, createdAt: now, transactions: txs });
              showToast(L.toastCustomerAdded);
            }
            saveState(state);
            close();
            render();
          }
        })
      ])
    ]);

    const backdrop = el('div', {
      className: 'modal-backdrop',
      onClick: (e) => { if (e.target === backdrop) close(); }
    }, card);
    modalRoot.appendChild(backdrop);
    nameInput.focus();
  }

  function openTransactionModal(customer, type) {
    const L = t();
    const isCredit = type === 'CREDIT';
    const modalRoot = document.getElementById('modal-root');
    modalRoot.textContent = '';

    let chosenMillis = Date.now();
    const amountInput = el('input', {
      className: 'text-input amount-lg',
      type: 'text',
      inputmode: 'numeric',
      placeholder: L.amountHint
    });
    const dateInput = el('input', {
      className: 'text-input',
      type: 'date',
      value: toDateInputValue(chosenMillis)
    });
    const todayBtn = el('button', {
      type: 'button',
      className: 'today-chip active',
      textContent: L.today,
      onClick: () => {
        chosenMillis = Date.now();
        dateInput.value = toDateInputValue(chosenMillis);
        todayBtn.classList.add('active');
      }
    });
    dateInput.addEventListener('change', () => {
      chosenMillis = fromDateInputValue(dateInput.value);
      todayBtn.classList.toggle('active', isSameDay(chosenMillis, Date.now()));
    });

    const noteInput = el('input', {
      className: 'text-input',
      type: 'text',
      placeholder: isCredit ? L.creditNoteHint : L.paymentNoteHint
    });
    const errAmt = el('div', { className: 'field-error' });
    const close = () => { modalRoot.textContent = ''; };

    const card = el('div', { className: 'modal-card' }, [
      el('h2', {
        className: 'modal-title' + (isCredit ? ' credit' : ''),
        textContent: isCredit ? L.creditTitle : L.paymentTitle
      }),
      el('div', { className: 'field-group' }, [
        el('label', { className: 'field-label', textContent: L.amountLabel }),
        amountInput,
        errAmt
      ]),
      el('div', { className: 'field-group' }, [
        el('label', { className: 'field-label', textContent: L.dateLabel }),
        el('div', { className: 'date-row' }, [todayBtn, dateInput])
      ]),
      el('div', { className: 'field-group' }, [
        el('label', { className: 'field-label', textContent: L.noteLabel }),
        noteInput
      ]),
      el('div', { className: 'modal-actions' }, [
        el('button', { className: 'btn btn-outline btn-cancel', textContent: L.cancel, onClick: close }),
        el('button', {
          className: 'btn btn-save ' + (isCredit ? 'btn-credit' : 'btn-primary'),
          style: 'min-height: 48px',
          textContent: L.saveEntry,
          onClick: () => {
            errAmt.textContent = '';
            const amt = parseTaka(amountInput.value);
            if (!amt) { errAmt.textContent = L.errAmount; return; }
            customer.transactions.push({
              id: ++state.nextId,
              type,
              amount: amt,
              transactionDate: chosenMillis,
              note: noteInput.value.trim()
            });
            saveState(state);
            close();
            showToast(L.toastEntrySaved);
            render();
          }
        })
      ])
    ]);

    const backdrop = el('div', {
      className: 'modal-backdrop',
      onClick: (e) => { if (e.target === backdrop) close(); }
    }, card);
    modalRoot.appendChild(backdrop);
    amountInput.focus();
  }

  function openConfirmModal(title, body, onConfirm) {
    const L = t();
    const modalRoot = document.getElementById('modal-root');
    modalRoot.textContent = '';
    const close = () => { modalRoot.textContent = ''; };

    const card = el('div', { className: 'modal-card' }, [
      el('h2', { className: 'modal-title credit', textContent: title }),
      el('p', { style: 'margin:0; font-size:16px; line-height:1.45', textContent: body }),
      el('div', { className: 'modal-actions' }, [
        el('button', { className: 'btn btn-outline btn-cancel', textContent: L.cancel, onClick: close }),
        el('button', {
          className: 'btn btn-credit btn-save',
          style: 'min-height: 48px',
          textContent: L.confirmDelete,
          onClick: () => { close(); onConfirm(); }
        })
      ])
    ]);

    const backdrop = el('div', {
      className: 'modal-backdrop',
      onClick: (e) => { if (e.target === backdrop) close(); }
    }, card);
    modalRoot.appendChild(backdrop);
  }

  function openRestoreChoiceModal(backup) {
    const L = t();
    const lang = state.language;
    const modalRoot = document.getElementById('modal-root');
    modalRoot.textContent = '';
    const close = () => { modalRoot.textContent = ''; };
    const txCount = backup.customers.reduce((s, c) => s + (c.transactions || []).length, 0);

    const card = el('div', { className: 'modal-card' }, [
      el('h2', { className: 'modal-title', textContent: L.restoreTitle }),
      el('p', {
        style: 'margin:0; font-size:16px; line-height:1.45',
        textContent: L.restoreBody(formatCount(backup.customers.length, lang), formatCount(txCount, lang))
      }),
      el('button', {
        className: 'btn btn-primary',
        style: 'min-height:48px; font-size:14px',
        textContent: L.restoreReplace,
        onClick: () => {
          state.customers = backup.customers.map((bc) => ({
            id: ++state.nextId,
            name: String(bc.name || '').trim(),
            phone: normalizePhoneInput(bc.phone || ''),
            createdAt: Number(bc.createdAt || Date.now()),
            transactions: (bc.transactions || []).filter((tx) => tx.amount > 0).map((tx) => ({
              id: ++state.nextId,
              type: tx.type === 'PAYMENT' ? 'PAYMENT' : 'CREDIT',
              amount: Number(tx.amount),
              transactionDate: Number(tx.transactionDate || Date.now()),
              note: String(tx.note || '').trim()
            }))
          }));
          if (backup.shopName) state.shopName = String(backup.shopName).trim();
          saveState(state);
          close();
          showToast(L.toastRestored);
          render();
        }
      }),
      el('button', {
        className: 'btn btn-outline-green',
        style: 'min-height:48px; font-size:14px',
        textContent: L.restoreMerge,
        onClick: () => {
          for (const bc of backup.customers) {
            const cleanPhone = normalizePhoneInput(bc.phone || '');
            const cleanName = String(bc.name || '').trim();
            let target = state.customers.find((c) =>
              (cleanPhone && c.phone === cleanPhone) || c.name.toLowerCase() === cleanName.toLowerCase()
            );
            if (!target) {
              target = {
                id: ++state.nextId,
                name: cleanName,
                phone: cleanPhone,
                createdAt: Number(bc.createdAt || Date.now()),
                transactions: []
              };
              state.customers.push(target);
            }
            for (const bt of (bc.transactions || [])) {
              if (!(bt.amount > 0)) continue;
              const type = bt.type === 'PAYMENT' ? 'PAYMENT' : 'CREDIT';
              const note = String(bt.note || '').trim();
              const exists = target.transactions.some((ex) =>
                ex.type === type && ex.amount === Number(bt.amount) &&
                ex.transactionDate === Number(bt.transactionDate) && ex.note === note
              );
              if (!exists) {
                target.transactions.push({
                  id: ++state.nextId,
                  type,
                  amount: Number(bt.amount),
                  transactionDate: Number(bt.transactionDate || Date.now()),
                  note
                });
              }
            }
          }
          if (!state.shopName && backup.shopName) state.shopName = String(backup.shopName).trim();
          saveState(state);
          close();
          showToast(L.toastRestored);
          render();
        }
      }),
      el('button', { className: 'btn btn-outline', style: 'min-height:46px; font-size:14px', textContent: L.cancel, onClick: close })
    ]);

    const backdrop = el('div', {
      className: 'modal-backdrop',
      onClick: (e) => { if (e.target === backdrop) close(); }
    }, card);
    modalRoot.appendChild(backdrop);
  }

  function renderLanguageToggle() {
    const isBn = state.language === 'bn';
    return el('button', {
      className: 'lang-pill',
      type: 'button',
      'aria-label': 'Switch language',
      onClick: toggleLanguage
    }, [
      el('span', { className: 'lang-seg' + (isBn ? ' active' : ''), textContent: 'বাং' }),
      el('span', { className: 'lang-seg' + (!isBn ? ' active' : ''), textContent: 'EN' })
    ]);
  }

  function renderHome(root) {
    const L = t();
    const lang = state.language;
    const summary = calcDailySummary();
    const customers = getSortedFilteredCustomers();

    const topBar = el('header', { className: 'top-bar' }, [
      el('div', { className: 'top-bar-inner' }, [
        el('img', { className: 'header-logo', src: './icon-192.png', alt: 'Credit ledger' }),
        el('div', { className: 'header-title-wrap' }, [
          el('h1', { className: 'header-title', textContent: L.homeTitle }),
          el('p', { className: 'header-subtitle', textContent: L.homeSubtitle })
        ]),
        el('div', { className: 'header-actions' }, [
          renderLanguageToggle(),
          el('button', {
            className: 'header-btn',
            type: 'button',
            textContent: L.backup,
            onClick: () => { view = 'backup'; render(); }
          })
        ])
      ])
    ]);

    const searchInput = el('input', {
      className: 'search-input',
      type: 'text',
      value: searchQuery,
      placeholder: L.searchPlaceholder,
      onInput: (e) => {
        searchQuery = e.target.value;
        const caret = e.target.selectionStart;
        render();
        const nextInput = document.querySelector('.search-input');
        if (nextInput) {
          nextInput.focus();
          if (caret !== null) nextInput.setSelectionRange(caret, caret);
        }
      }
    });

    const listContainer = el('div', { style: 'display:flex; flex-direction:column; gap:12px;' });
    if (customers.length === 0) {
      const isSearching = Boolean(searchQuery.trim());
      listContainer.appendChild(el('div', { className: 'glass-card empty-card' }, [
        el('div', { style: 'font-size:18px; font-weight:700;', textContent: L.emptyCustomers }),
        el('div', { style: 'font-size:14px; color:var(--ink-sub); margin-top:6px;', textContent: isSearching ? L.emptySearchHint : L.emptyCustomersHint }),
        !isSearching ? el('button', {
          type: 'button',
          className: 'btn btn-outline-green guide-trigger-btn',
          textContent: '❓ ' + L.openGuide,
          onClick: () => { view = 'guide'; render(); }
        }) : null
      ]));
    } else {
      customers.forEach((c, idx) => {
        const isGreen = idx % 2 === 0;
        let dueContent;
        if (c.totalDue > 0) {
          dueContent = [
            el('div', { className: 'due-amount due', textContent: formatTaka(c.totalDue, lang) }),
            el('div', { className: 'due-caption due', textContent: L.due })
          ];
        } else if (c.totalDue < 0) {
          dueContent = [
            el('div', { className: 'due-amount advance', textContent: formatTaka(-c.totalDue, lang) }),
            el('div', { className: 'due-caption advance', textContent: L.advance })
          ];
        } else {
          dueContent = [
            el('div', { className: 'settled-badge', textContent: '✓ ' + L.paid })
          ];
        }

        const card = el('button', {
          type: 'button',
          className: 'customer-card ' + (isGreen ? 'marble-green' : 'marble-gold'),
          onClick: () => {
            selectedCustomerId = c.id;
            view = 'detail';
            render();
          }
        }, [
          el('div', { className: 'avatar-circle', textContent: (c.name[0] || '?') }),
          el('div', { className: 'customer-info' }, [
            el('div', { className: 'customer-name', textContent: c.name }),
            el('div', { className: 'customer-phone', textContent: formatPhone(c.phone, lang) })
          ]),
          el('div', { className: 'due-pill-box' }, dueContent),
          el('span', { className: 'chevron', textContent: '›' })
        ]);
        listContainer.appendChild(card);
      });
    }

    const main = el('main', { className: 'main-content' }, [
      el('div', { className: 'hero-marble-card' }, [
        el('div', { className: 'hero-label', textContent: L.totalDue }),
        el('div', { className: 'hero-amount', textContent: formatTaka(summary.totalDueAll, lang) })
      ]),
      el('div', { className: 'stats-row' }, [
        el('div', { className: 'glass-card stat-card' }, [
          el('span', { className: 'stat-pill credit', textContent: L.todayCredit }),
          el('div', { className: 'stat-value credit', textContent: formatTaka(summary.todayCredit, lang) })
        ]),
        el('div', { className: 'glass-card stat-card' }, [
          el('span', { className: 'stat-pill payment', textContent: L.todayCollection }),
          el('div', { className: 'stat-value payment', textContent: formatTaka(summary.todayPayment, lang) })
        ])
      ]),
      el('div', { className: 'search-wrap' }, [
        el('span', { className: 'search-icon', textContent: '🔍' }),
        searchInput,
        searchQuery ? el('button', {
          type: 'button',
          className: 'search-clear',
          textContent: '✕',
          onClick: () => { searchQuery = ''; render(); }
        }) : null
      ]),
      el('div', { className: 'list-header' }, [
        el('div', {}, [
          el('h2', { className: 'list-title', textContent: L.customerList }),
          el('p', { className: 'list-sub', textContent: L.sortHint })
        ]),
        el('span', {
          className: 'count-badge-highlight',
          textContent: '👥 ' + L.countFormat(formatCount(customers.length, lang))
        })
      ]),
      listContainer
    ]);

    const bottomBar = el('div', { className: 'bottom-bar' }, [
      el('div', { className: 'bottom-bar-inner' }, [
        el('button', {
          type: 'button',
          className: 'btn btn-primary',
          textContent: L.addCustomer,
          onClick: () => openCustomerModal(null)
        })
      ])
    ]);

    root.appendChild(topBar);
    root.appendChild(main);
    root.appendChild(bottomBar);
  }

  function renderDetail(root) {
    const L = t();
    const lang = state.language;
    const customer = state.customers.find((c) => c.id === selectedCustomerId);
    if (!customer) { view = 'home'; renderHome(root); return; }

    const totalDue = calcCustomerDue(customer);
    const txs = [...(customer.transactions || [])].sort((a, b) => b.transactionDate - a.transactionDate);

    const topBar = el('header', { className: 'top-bar' }, [
      el('div', { className: 'top-bar-inner' }, [
        el('button', {
          type: 'button',
          className: 'back-btn',
          textContent: '←',
          onClick: () => { view = 'home'; render(); }
        }),
        el('div', { className: 'header-title-wrap' }, [
          el('h1', { className: 'header-title', textContent: L.detailTitle })
        ]),
        renderLanguageToggle()
      ])
    ]);

    const isDue = totalDue > 0;
    const isAdv = totalDue < 0;

    const historyNodes = txs.length === 0
      ? [el('div', { className: 'glass-card empty-card' }, [
          el('div', { style: 'font-size:18px; font-weight:700;', textContent: L.noHistory }),
          el('div', { style: 'font-size:14px; color:var(--ink-sub); margin-top:6px;', textContent: L.noHistoryHint })
        ])]
      : txs.map((tx) => {
          const isCred = tx.type === 'CREDIT';
          return el('div', { className: 'glass-card history-card' }, [
            el('div', { className: 'history-meta' }, [
              el('div', { className: 'history-top' }, [
                el('span', {
                  className: 'stat-pill ' + (isCred ? 'credit' : 'payment'),
                  textContent: isCred ? L.creditGiven : L.paymentGot
                }),
                el('span', { className: 'history-date', textContent: formatDate(tx.transactionDate, lang) })
              ]),
              el('div', {
                className: 'history-note' + (tx.note ? '' : ' empty'),
                textContent: tx.note || L.noNote
              })
            ]),
            el('div', { className: 'history-right' }, [
              el('span', {
                className: 'history-amt ' + (isCred ? 'credit' : 'payment'),
                textContent: formatTaka(tx.amount, lang)
              }),
              el('button', {
                type: 'button',
                className: 'icon-delete-btn',
                textContent: '🗑',
                onClick: () => openConfirmModal(
                  L.confirmDelTx,
                  L.confirmDelTxBody(formatTaka(tx.amount, lang)),
                  () => {
                    customer.transactions = customer.transactions.filter((x) => x.id !== tx.id);
                    saveState(state);
                    showToast(L.toastEntryDeleted);
                    render();
                  }
                )
              })
            ])
          ]);
        });

    const main = el('main', { className: 'main-content no-bottom-bar' }, [
      el('div', { className: 'glass-card detail-card' }, [
        el('div', { className: 'detail-header' }, [
          el('div', {}, [
            el('h2', { className: 'detail-name', textContent: customer.name }),
            el('p', { className: 'detail-phone', textContent: formatPhone(customer.phone, lang) })
          ]),
          el('div', { className: 'balance-badge ' + (isDue ? 'due' : 'clear') }, [
            el('div', { className: 'balance-badge-label', textContent: isAdv ? L.currentAdvance : L.currentDue }),
            el('div', { className: 'balance-badge-amount', textContent: formatTaka(isAdv ? -totalDue : totalDue, lang) })
          ])
        ]),
        el('div', { className: 'quick-actions-row' }, [
          el('button', {
            type: 'button',
            className: 'btn btn-outline',
            textContent: '📞 ' + L.call,
            onClick: () => { window.location.href = 'tel:' + normalizePhoneInput(customer.phone); }
          }),
          el('button', {
            type: 'button',
            className: 'btn btn-outline',
            textContent: '✎ ' + L.edit,
            onClick: () => openCustomerModal(customer)
          }),
          el('button', {
            type: 'button',
            className: 'btn btn-outline-danger',
            textContent: '🗑 ' + L.delete,
            onClick: () => openConfirmModal(
              L.confirmDelCustomer,
              L.confirmDelCustomerBody(customer.name),
              () => {
                state.customers = state.customers.filter((c) => c.id !== customer.id);
                saveState(state);
                view = 'home';
                render();
              }
            )
          })
        ])
      ]),
      el('div', {}, [
        el('button', {
          type: 'button',
          className: 'btn btn-whatsapp',
          disabled: !isDue,
          textContent: '💬 ' + L.whatsappRemind,
          onClick: () => {
            if (!isDue) return;
            const shop = (state.shopName || '').trim();
            const msg = lang === 'bn'
              ? `আসসালামু আলাইকুম ${customer.name},\n${shop ? shop + ' থেকে বলছি। ' : ''}আপনার বর্তমান বাকি ${formatTaka(totalDue, 'bn')}। সুবিধা মতো পরিশোধ করে দিলে খুব উপকার হতো। ধন্যবাদ।`
              : `Assalamu Alaikum ${customer.name},\n${shop ? 'This is from ' + shop + '. ' : ''}Your current due balance is ${formatTaka(totalDue, 'en')}. Please pay at your convenience. Thank you.`;
            const url = `https://wa.me/${normalizeWhatsAppPhone(customer.phone)}?text=${encodeURIComponent(msg)}`;
            window.open(url, '_blank', 'noopener,noreferrer');
          }
        }),
        !isDue ? el('p', { className: 'helper-note', textContent: L.noDueHint }) : null
      ]),
      el('div', { className: 'two-col-row' }, [
        el('button', {
          type: 'button',
          className: 'btn btn-credit',
          textContent: '＋ ' + L.creditGiven,
          onClick: () => openTransactionModal(customer, 'CREDIT')
        }),
        el('button', {
          type: 'button',
          className: 'btn btn-payment',
          textContent: '✓ ' + L.paymentGot,
          onClick: () => openTransactionModal(customer, 'PAYMENT')
        })
      ]),
      el('h3', { className: 'list-title', style: 'margin-top:6px;', textContent: L.historyHeader }),
      ...historyNodes
    ]);

    root.appendChild(topBar);
    root.appendChild(main);
  }

  function renderBackup(root) {
    const L = t();
    const topBar = el('header', { className: 'top-bar' }, [
      el('div', { className: 'top-bar-inner' }, [
        el('button', {
          type: 'button',
          className: 'back-btn',
          textContent: '←',
          onClick: () => { view = 'home'; render(); }
        }),
        el('div', { className: 'header-title-wrap' }, [
          el('h1', { className: 'header-title', textContent: L.backupTitle })
        ]),
        renderLanguageToggle()
      ])
    ]);

    const shopInput = el('input', {
      className: 'text-input',
      type: 'text',
      value: state.shopName || '',
      placeholder: L.shopNameHint
    });

    const main = el('main', { className: 'main-content no-bottom-bar' }, [
      el('div', { className: 'glass-card detail-card' }, [
        el('h2', { className: 'list-title', textContent: '🏪 ' + L.shopInfo }),
        el('div', { className: 'field-group' }, [
          el('label', { className: 'field-label', textContent: L.shopNameLabel }),
          shopInput,
          el('span', { className: 'helper-note', textContent: L.shopNameHelper })
        ]),
        el('button', {
          type: 'button',
          className: 'btn btn-primary',
          textContent: L.saveShopName,
          onClick: () => {
            state.shopName = shopInput.value.trim();
            saveState(state);
            showToast(L.shopNameSaved);
          }
        })
      ]),
      el('div', { className: 'glass-card detail-card' }, [
        el('h2', { className: 'list-title', textContent: '💾 ' + L.exportTitle }),
        el('p', { style: 'margin:0; font-size:16px; color:var(--ink-sub);', textContent: L.exportDesc }),
        el('button', {
          type: 'button',
          className: 'btn btn-primary',
          textContent: L.exportBtn,
          onClick: () => {
            const payload = {
              version: 1,
              exportedAt: Date.now(),
              shopName: state.shopName || '',
              customers: state.customers.map((c) => ({
                name: c.name,
                phone: c.phone,
                createdAt: c.createdAt,
                transactions: (c.transactions || []).map((tx) => ({
                  type: tx.type,
                  amount: tx.amount,
                  transactionDate: tx.transactionDate,
                  note: tx.note || ''
                }))
              }))
            };
            const blob = new Blob([JSON.stringify(payload, null, 2)], { type: 'application/json' });
            const url = URL.createObjectURL(blob);
            const a = document.createElement('a');
            const d = new Date();
            const stamp = `${d.getFullYear()}${String(d.getMonth() + 1).padStart(2, '0')}${String(d.getDate()).padStart(2, '0')}_${String(d.getHours()).padStart(2, '0')}${String(d.getMinutes()).padStart(2, '0')}`;
            a.href = url;
            a.download = `baki_khata_backup_${stamp}.json`;
            a.click();
            URL.revokeObjectURL(url);
            showToast(L.toastExported);
          }
        })
      ]),
      el('div', { className: 'glass-card detail-card' }, [
        el('h2', { className: 'list-title', textContent: '📂 ' + L.importTitle }),
        el('p', { style: 'margin:0; font-size:16px; color:var(--ink-sub);', textContent: L.importDesc }),
        el('button', {
          type: 'button',
          className: 'btn btn-outline-green',
          textContent: L.importBtn,
          onClick: () => {
            const input = document.getElementById('backup-file-input');
            input.value = '';
            input.click();
          }
        })
      ]),
      el('div', { className: 'glass-card detail-card' }, [
        el('h2', { className: 'list-title', textContent: '❓ ' + L.guideSectionTitle }),
        el('p', { style: 'margin:0; font-size:16px; color:var(--ink-sub);', textContent: L.guideSectionDesc }),
        el('button', {
          type: 'button',
          className: 'btn btn-outline-green',
          textContent: L.openGuide,
          onClick: () => { view = 'guide'; render(); }
        })
      ])
    ]);

    root.appendChild(topBar);
    root.appendChild(main);
  }

  function renderGuide(root) {
    const L = t();
    const topBar = el('header', { className: 'top-bar' }, [
      el('div', { className: 'top-bar-inner' }, [
        el('button', {
          type: 'button',
          className: 'back-btn',
          textContent: '←',
          onClick: () => { view = 'home'; render(); }
        }),
        el('div', { className: 'header-title-wrap' }, [
          el('h1', { className: 'header-title', textContent: L.guideTitle })
        ]),
        renderLanguageToggle()
      ])
    ]);

    const cards = [
      { title: L.guideCard1Title, desc: L.guideCard1Desc, img: './guide-home.jpg' },
      { title: L.guideCard2Title, desc: L.guideCard2Desc, img: './guide-detail.jpg' },
      { title: L.guideCard3Title, desc: L.guideCard3Desc, img: './guide-backup.jpg' }
    ].map((item) =>
      el('div', { className: 'glass-card detail-card' }, [
        el('h2', { className: 'list-title', style: 'color:var(--emerald);', textContent: item.title }),
        el('img', { className: 'guide-img', src: item.img, alt: item.title, loading: 'lazy' }),
        el('p', { className: 'guide-desc', textContent: item.desc })
      ])
    );

    const main = el('main', { className: 'main-content no-bottom-bar' }, cards);
    root.appendChild(topBar);
    root.appendChild(main);
  }

  document.getElementById('backup-file-input').addEventListener('change', (e) => {
    const file = e.target.files && e.target.files[0];
    if (!file) return;
    const reader = new FileReader();
    reader.onload = () => {
      try {
        const parsed = JSON.parse(String(reader.result));
        if (!parsed || !Array.isArray(parsed.customers) || parsed.customers.length === 0) {
          showToast(t().toastInvalidBackup);
          return;
        }
        openRestoreChoiceModal(parsed);
      } catch {
        showToast(t().toastInvalidBackup);
      }
    };
    reader.readAsText(file, 'utf-8');
  });

  function render() {
    const root = document.getElementById('app');
    root.textContent = '';
    if (view === 'home') renderHome(root);
    else if (view === 'detail') renderDetail(root);
    else if (view === 'backup') renderBackup(root);
    else renderGuide(root);
  }

  if ('serviceWorker' in navigator && location.protocol.startsWith('http')) {
    navigator.serviceWorker.register('./sw.js').catch(() => {});
  }

  render();
})();
