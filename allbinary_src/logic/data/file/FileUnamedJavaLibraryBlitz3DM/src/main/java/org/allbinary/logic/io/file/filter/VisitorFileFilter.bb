; jpackage org.allbinary.logic.io.file.filter
; jclass VisitorFileFilter extends Object implements FileFilter
; jfield VisitorFileFilter booleanVisitorInterface
Global VisitorFileFilter__sinit% = 0
Function VisitorFileFilter__clinit%()
    If (VisitorFileFilter__sinit <> 0) Then
        Return 0
    EndIf
    VisitorFileFilter__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VisitorFileFilter__initFields%(this%)
    Return 0
    Return 0
End Function
Function VisitorFileFilter__init_1%(this%, p_booleanVisitorInterface%)
    Local l_booleanVisitorInterface%
    l_booleanVisitorInterface = p_booleanVisitorInterface
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    VisitorFileFilter__initFields(this)
    VisitorFileFilter__uset_booleanVisitorInterface(this, l_booleanVisitorInterface)
    Return 0
    Return 0
End Function
Function VisitorFileFilter__new_1%(p_booleanVisitorInterface%)
    Local this%
    VisitorFileFilter__clinit()
    this = jnew(jcid_VisitorFileFilter, jsize_VisitorFileFilter)
    VisitorFileFilter__init_1(this, p_booleanVisitorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function VisitorFileFilter__m_accept_1__pO%(this%, p_file%)
    Local l_file%, l_abFile%, l_isFileAcceptable%, jt_0%
    l_file = p_file
    l_abFile = FileWrapperUtil__s_wrapFile_1__hO(l_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_isFileAcceptable = jm_booleanValue_0((jm_visit_1__hO(VisitorFileFilter__uget_booleanVisitorInterface(this), l_abFile)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_isFileAcceptable <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isDirectory_0(l_file) <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function
Function VisitorFileFilter__m_accept_1__pO%(this%, p_file%)
    Local l_file%, l_isFileAcceptable%, jt_0%
    l_file = p_file
    l_isFileAcceptable = jm_booleanValue_0((jm_visit_1__hO(VisitorFileFilter__uget_booleanVisitorInterface(this), l_file)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (l_isFileAcceptable <> 0)
    If Not jt_0 Then
        jt_0 = (jm_isDirectory_0(l_file) <> 0)
    EndIf
    Return jt_0
    Return 0
    Return 0
End Function

