; jpackage org.allbinary.animation
; jclass VectorExplosionType extends Object
Global VectorExplosionType__sinit% = 0
Function VectorExplosionType__clinit%()
    If (VectorExplosionType__sinit <> 0) Then
        Return 0
    EndIf
    VectorExplosionType__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function VectorExplosionType__initFields%(this%)
    Return 0
    Return 0
End Function
Function VectorExplosionType__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return VectorExplosionType__initFields(this)
    Return 0
End Function
Function VectorExplosionType__new_0%()
    Local this%
    VectorExplosionType__clinit()
    this = jnew(jcid_VectorExplosionType, jsize_VectorExplosionType)
    VectorExplosionType__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

