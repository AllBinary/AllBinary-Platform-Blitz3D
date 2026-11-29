; jpackage org.allbinary.logic.math
; jclass ScaleFactorFactory extends Object
; jfield ScaleFactorFactory DEFAULT_SCALE_FACTOR DEFAULT_SCALE_VALUE
Global ScaleFactorFactory__sinit% = 0
Global ScaleFactorFactory__sv_instance% = 0
Function ScaleFactorFactory__sget_instance%()
    ScaleFactorFactory__clinit()
    Return ScaleFactorFactory__sv_instance
    Return 0
End Function
Function ScaleFactorFactory__sset_instance%(v%)
    ScaleFactorFactory__clinit()
    ScaleFactorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ScaleFactorFactory__clinit%()
    If (ScaleFactorFactory__sinit <> 0) Then
        Return 0
    EndIf
    ScaleFactorFactory__sinit = 1
    Object__clinit()
    ScaleFactorFactory__sv_instance = ScaleFactorFactory__new_0()
    Return 0
    Return 0
End Function
Function ScaleFactorFactory__initFields%(this%)
    ScaleFactorFactory__uset_DEFAULT_SCALE_FACTOR(this, 10)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ScaleFactorFactory__uset_DEFAULT_SCALE_VALUE(this, 1024)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ScaleFactorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ScaleFactorFactory__initFields(this)
    Return 0
End Function
Function ScaleFactorFactory__new_0%()
    Local this%
    ScaleFactorFactory__clinit()
    this = jnew(jcid_ScaleFactorFactory, jsize_ScaleFactorFactory)
    ScaleFactorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ScaleFactorFactory__s_getInstance_0%()
    ScaleFactorFactory__clinit()
    Return ScaleFactorFactory__sget_instance()
    Return 0
    Return 0
End Function

