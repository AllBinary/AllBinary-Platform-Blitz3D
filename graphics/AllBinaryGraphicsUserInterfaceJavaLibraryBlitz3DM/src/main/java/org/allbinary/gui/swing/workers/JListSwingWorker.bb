; jpackage org.allbinary.gui.swing.workers
; jclass JListSwingWorker extends SwingWorker
; jfield JListSwingWorker jList listModel
Global JListSwingWorker__sinit% = 0
Function JListSwingWorker__clinit%()
    If (JListSwingWorker__sinit <> 0) Then
        Return 0
    EndIf
    JListSwingWorker__sinit = 1
    SwingWorker__clinit()
    Return 0
    Return 0
End Function
Function JListSwingWorker__initFields%(this%)
    Return 0
    Return 0
End Function
Function JListSwingWorker__init_2%(this%, p_jList%, p_listModel%)
    Local l_jList%, l_listModel%
    l_jList = p_jList
    l_listModel = p_listModel
    SwingWorker__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    JListSwingWorker__initFields(this)
    jm_setJList_1__hO(this, l_jList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setListModel_1__hO(this, l_listModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function JListSwingWorker__new_2%(p_jList%, p_listModel%)
    Local this%
    JListSwingWorker__clinit()
    this = jnew(jcid_JListSwingWorker, jsize_JListSwingWorker)
    JListSwingWorker__init_2(this, p_jList, p_listModel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function JListSwingWorker__m_doInBackground_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function JListSwingWorker__m_done_0%(this%)
    jm_setModel_1__hO(jm_getJList_0(this), jm_getListModel_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function JListSwingWorker__m_getJList_0%(this%)
    Return JListSwingWorker__uget_jList(this)
    Return 0
    Return 0
End Function
Function JListSwingWorker__m_setJList_1__pO%(this%, p_jList%)
    Local l_jList%
    l_jList = p_jList
    JListSwingWorker__uset_jList(this, l_jList)
    Return 0
    Return 0
End Function
Function JListSwingWorker__m_getListModel_0%(this%)
    Return JListSwingWorker__uget_listModel(this)
    Return 0
    Return 0
End Function
Function JListSwingWorker__m_setListModel_1__pO%(this%, p_listModel%)
    Local l_listModel%
    l_listModel = p_listModel
    JListSwingWorker__uset_listModel(this, l_listModel)
    Return 0
    Return 0
End Function

