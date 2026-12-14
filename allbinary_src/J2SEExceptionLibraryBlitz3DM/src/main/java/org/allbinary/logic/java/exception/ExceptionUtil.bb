; jpackage org.allbinary.logic.java.exception
; jclass ExceptionUtil extends Object
; jfield ExceptionUtil NONE
Global ExceptionUtil__sinit% = 0
Global ExceptionUtil__sv_instance% = 0
Function ExceptionUtil__sget_instance%()
    ExceptionUtil__clinit()
    Return ExceptionUtil__sv_instance
    Return 0
End Function
Function ExceptionUtil__sset_instance%(v%)
    ExceptionUtil__clinit()
    ExceptionUtil__sv_instance = v
    Return v
    Return 0
End Function
Global ExceptionUtil__sv_PRETEND_EXCEPTION% = 0
Function ExceptionUtil__sget_PRETEND_EXCEPTION%()
    ExceptionUtil__clinit()
    Return ExceptionUtil__sv_PRETEND_EXCEPTION
    Return 0
End Function
Function ExceptionUtil__sset_PRETEND_EXCEPTION%(v%)
    ExceptionUtil__clinit()
    ExceptionUtil__sv_PRETEND_EXCEPTION = v
    Return v
    Return 0
End Function
Function ExceptionUtil__clinit%()
    If (ExceptionUtil__sinit <> 0) Then
        Return 0
    EndIf
    ExceptionUtil__sinit = 1
    Object__clinit()
    ExceptionUtil__sv_instance = ExceptionUtil__new_0()
    ExceptionUtil__sv_PRETEND_EXCEPTION = Exception__new_1(jr_str(jls_86bec1b70a5cf57e))
    Return 0
    Return 0
End Function
Function ExceptionUtil__initFields%(this%)
    ExceptionUtil__uset_NONE(this, jr_str(jls_2e8233d420ab6d40))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ExceptionUtil__s_getInstance_0%()
    ExceptionUtil__clinit()
    Return ExceptionUtil__sget_instance()
    Return 0
    Return 0
End Function
Function ExceptionUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ExceptionUtil__initFields(this)
    Return 0
    Return 0
End Function
Function ExceptionUtil__new_0%()
    Local this%
    ExceptionUtil__clinit()
    this = jnew(jcid_ExceptionUtil, jsize_ExceptionUtil)
    ExceptionUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ExceptionUtil__m_getStackTrace_1__pO%(this%, p_e%)
    Local l_e%, l_byteArrayOutputStream%, l_printStream%, l_output%
    l_e = p_e
    If (l_e <> 0) Then
        l_byteArrayOutputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_printStream = PrintStream__new_1(l_byteArrayOutputStream)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_printStackTrace_1__hO__xPrintStream(l_e, l_printStream)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_output = jm_toString_0(l_byteArrayOutputStream)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jr_newString1(l_output)
    EndIf
    Return ExceptionUtil__uget_NONE(this)
    Return 0
    Return 0
End Function
; jstr jls_2e8233d420ab6d40 "No Stack Trace"
; jstr jls_86bec1b70a5cf57e "Not Really An Exception"

