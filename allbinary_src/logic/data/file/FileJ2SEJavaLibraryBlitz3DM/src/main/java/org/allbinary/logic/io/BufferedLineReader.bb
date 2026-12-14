; jpackage org.allbinary.logic.io
; jclass BufferedLineReader extends Object
; jfield BufferedLineReader tmpIn
Global BufferedLineReader__sinit% = 0
Function BufferedLineReader__clinit%()
    If (BufferedLineReader__sinit <> 0) Then
        Return 0
    EndIf
    BufferedLineReader__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BufferedLineReader__initFields%(this%)
    Return 0
    Return 0
End Function
Function BufferedLineReader__init_1%(this%, p_file%)
    Local l_file%
    l_file = p_file
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BufferedLineReader__initFields(this)
    BufferedLineReader__uset_tmpIn(this, BufferedReader__new_1(FileReader__new_1(AbFileNativeUtil__s_get_1__hO__xAbFile(l_file))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BufferedLineReader__new_1%(p_file%)
    Local this%
    BufferedLineReader__clinit()
    this = jnew(jcid_BufferedLineReader, jsize_BufferedLineReader)
    BufferedLineReader__init_1(this, p_file)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BufferedLineReader__m_readUpToLines_1__pL%(this%, p_readAheadIndex%)
    Local l_readAheadIndex%
    l_readAheadIndex = p_readAheadIndex
    Return 0
    Return 0
End Function
Function BufferedLineReader__m_readLine_0%(this%)
    Return jm_readLine_0(BufferedLineReader__uget_tmpIn(this))
    Return 0
    Return 0
End Function
Function BufferedLineReader__m_ready_0%(this%)
    Return jm_ready_0(BufferedLineReader__uget_tmpIn(this))
    Return 0
    Return 0
End Function
Function BufferedLineReader__m_getSize_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function BufferedLineReader__m_getCurrent_0%(this%)
    Return 0
    Return 0
    Return 0
End Function

