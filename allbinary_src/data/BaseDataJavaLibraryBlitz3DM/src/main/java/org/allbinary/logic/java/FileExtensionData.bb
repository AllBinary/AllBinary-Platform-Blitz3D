; jpackage org.allbinary.logic.java
; jclass FileExtensionData extends Object
; jfield FileExtensionData DOT_JAVA_SOURCE JAVA_SOURCE
Global FileExtensionData__sinit% = 0
Global FileExtensionData__sv_instance% = 0
Function FileExtensionData__sget_instance%()
    FileExtensionData__clinit()
    Return FileExtensionData__sv_instance
    Return 0
End Function
Function FileExtensionData__sset_instance%(v%)
    FileExtensionData__clinit()
    FileExtensionData__sv_instance = v
    Return v
    Return 0
End Function
Function FileExtensionData__clinit%()
    If (FileExtensionData__sinit <> 0) Then
        Return 0
    EndIf
    FileExtensionData__sinit = 1
    Object__clinit()
    FileExtensionData__sv_instance = FileExtensionData__new_0()
    Return 0
    Return 0
End Function
Function FileExtensionData__initFields%(this%)
    FileExtensionData__uset_DOT_JAVA_SOURCE(this, jr_str(jls_c13638446be2ff22))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileExtensionData__uset_JAVA_SOURCE(this, jr_str(jls_93f725a07423fe1c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FileExtensionData__s_getInstance_0%()
    FileExtensionData__clinit()
    Return FileExtensionData__sget_instance()
    Return 0
    Return 0
End Function
Function FileExtensionData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FileExtensionData__initFields(this)
    Return 0
    Return 0
End Function
Function FileExtensionData__new_0%()
    Local this%
    FileExtensionData__clinit()
    this = jnew(jcid_FileExtensionData, jsize_FileExtensionData)
    FileExtensionData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_93f725a07423fe1c "java"
; jstr jls_c13638446be2ff22 ".java"

