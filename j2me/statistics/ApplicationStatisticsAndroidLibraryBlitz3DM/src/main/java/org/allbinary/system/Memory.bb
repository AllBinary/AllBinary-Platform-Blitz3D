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
    Local l_stringBuffer%, l_maxUtilizedMemoryAvailable%, l_memoryUsed%
    Memory__clinit()
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_maxUtilizedMemoryAvailable = jm_maxMemory_0(Runtime__s_getRuntime_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_memoryUsed = jm_totalMemory_0(Runtime__s_getRuntime_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_224c43c4696d74e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, l_maxUtilizedMemoryAvailable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6666cd76f9695646))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, jm_maxMemory_0(Runtime__s_getRuntime_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_9a05f4baa2a53bac))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, l_memoryUsed)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_32a6e7dd648bc950))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, (l_maxUtilizedMemoryAvailable - l_memoryUsed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_6666cd76f9695646))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendlong_1__hL(l_stringBuffer, (jm_maxMemory_0(Runtime__s_getRuntime_0()) - l_memoryUsed))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_224c43c4696d74e6 "APK Memory: Available: "
; jstr jls_32a6e7dd648bc950 " Free: "
; jstr jls_6666cd76f9695646 "/"
; jstr jls_9a05f4baa2a53bac " Used: "

