; jpackage org.allbinary.android
; jclass NullParcelable extends Object implements Parcelable
Global NullParcelable__sinit% = 0
Global NullParcelable__sv_NULL_PARCELABLE% = 0
Function NullParcelable__sget_NULL_PARCELABLE%()
    NullParcelable__clinit()
    Return NullParcelable__sv_NULL_PARCELABLE
    Return 0
End Function
Function NullParcelable__sset_NULL_PARCELABLE%(v%)
    NullParcelable__clinit()
    NullParcelable__sv_NULL_PARCELABLE = v
    Return v
    Return 0
End Function
Function NullParcelable__clinit%()
    If (NullParcelable__sinit <> 0) Then
        Return 0
    EndIf
    NullParcelable__sinit = 1
    Object__clinit()
    NullParcelable__sv_NULL_PARCELABLE = NullParcelable__new_0()
    Return 0
    Return 0
End Function
Function NullParcelable__initFields%(this%)
    Return 0
    Return 0
End Function
Function NullParcelable__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NullParcelable__initFields(this)
    Return 0
End Function
Function NullParcelable__new_0%()
    Local this%
    NullParcelable__clinit()
    this = jnew(jcid_NullParcelable, jsize_NullParcelable)
    NullParcelable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NullParcelable__m_describeContents_0%(this%)
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function NullParcelable__m_writeToParcel_2__pOI%(this%, p_dest%, p_flags%)
    Local l_dest%, l_flags%
    l_dest = p_dest
    l_flags = p_flags
    Return 0
    Return 0
End Function

