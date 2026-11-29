; jpackage org.allbinary.input.magnetic.field
; jclass AllBinaryMagneticFieldSensor extends AllBinarySensor
Global AllBinaryMagneticFieldSensor__sinit% = 0
Function AllBinaryMagneticFieldSensor__clinit%()
    If (AllBinaryMagneticFieldSensor__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryMagneticFieldSensor__sinit = 1
    AllBinarySensor__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryMagneticFieldSensor__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryMagneticFieldSensor__init_0%(this%)
    AllBinarySensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryMagneticFieldSensor__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryMagneticFieldSensor__new_0%()
    Local this%
    AllBinaryMagneticFieldSensor__clinit()
    this = jnew(jcid_AllBinaryMagneticFieldSensor, jsize_AllBinaryMagneticFieldSensor)
    AllBinaryMagneticFieldSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

