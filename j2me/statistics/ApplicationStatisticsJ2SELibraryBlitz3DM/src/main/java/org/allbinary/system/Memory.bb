; jpackage org.allbinary.system
; jclass Memory extends Object
Global Memory__sinit% = 0
Function Memory__clinit%()
    If (Memory__sinit <> 0) Then
        Return 0
    EndIf
    Memory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Memory__initFields%(this%)
    Return 0
    Return 0
End Function
Function Memory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return Memory__initFields(this)
    Return 0
End Function
Function Memory__new_0%()
    Local this%
    Memory__clinit()
    this = jnew(jcid_Memory, jsize_Memory)
    Memory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Memory__s_getInfo_0%()
    Local l_stringBuffer%
    Memory__clinit()
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_163452be3921af88))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, jm_freeMemory_0(Runtime__s_getRuntime_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_2a9ad37cf738642d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, jm_maxMemory_0(Runtime__s_getRuntime_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_8ca335ed0a0b0851))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, jm_totalMemory_0(Runtime__s_getRuntime_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_163452be3921af88 "Memory: Free: "
; jstr jls_2a9ad37cf738642d " Max: "
; jstr jls_8ca335ed0a0b0851 " Total: "

