; jpackage org.allbinary.game.input
; jclass AndroidAPI1KeyFactory extends AndroidKeyFactory
Global AndroidAPI1KeyFactory__sinit% = 0
Global AndroidAPI1KeyFactory__sv_instance% = 0
Function AndroidAPI1KeyFactory__sget_instance%()
    AndroidAPI1KeyFactory__clinit()
    Return AndroidAPI1KeyFactory__sv_instance
    Return 0
End Function
Function AndroidAPI1KeyFactory__sset_instance%(v%)
    AndroidAPI1KeyFactory__clinit()
    AndroidAPI1KeyFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AndroidAPI1KeyFactory__clinit%()
    If (AndroidAPI1KeyFactory__sinit <> 0) Then
        Return 0
    EndIf
    AndroidAPI1KeyFactory__sinit = 1
    AndroidKeyFactory__clinit()
    AndroidAPI1KeyFactory__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AndroidAPI1KeyFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AndroidAPI1KeyFactory__s_getInstance_0%()
    AndroidAPI1KeyFactory__clinit()
    If (AndroidAPI1KeyFactory__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        AndroidAPI1KeyFactory__sset_instance(AndroidAPI1KeyFactory__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AndroidAPI1KeyFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AndroidAPI1KeyFactory__init_0%(this%)
    AndroidKeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AndroidAPI1KeyFactory__initFields(this)
    Return 0
    Return 0
End Function
Function AndroidAPI1KeyFactory__new_0%()
    Local this%
    AndroidAPI1KeyFactory__clinit()
    this = jnew(jcid_AndroidAPI1KeyFactory, jsize_AndroidAPI1KeyFactory)
    AndroidAPI1KeyFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

