; jpackage org.allbinary.input.magnetic.field
; jclass NoMagneticFieldSensor extends AllBinaryMagneticFieldSensor implements AllBinarySensorListener
Global NoMagneticFieldSensor__sinit% = 0
Function NoMagneticFieldSensor__clinit%()
    If (NoMagneticFieldSensor__sinit <> 0) Then
        Return 0
    EndIf
    NoMagneticFieldSensor__sinit = 1
    AllBinaryMagneticFieldSensor__clinit()
    Return 0
    Return 0
End Function
Function NoMagneticFieldSensor__initFields%(this%)
    Return 0
    Return 0
End Function
Function NoMagneticFieldSensor__init_0%(this%)
    AllBinaryMagneticFieldSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return NoMagneticFieldSensor__initFields(this)
    Return 0
End Function
Function NoMagneticFieldSensor__new_0%()
    Local this%
    NoMagneticFieldSensor__clinit()
    this = jnew(jcid_NoMagneticFieldSensor, jsize_NoMagneticFieldSensor)
    NoMagneticFieldSensor__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function NoMagneticFieldSensor__m_getOrientation_0%(this%)
    Return Orientation__sget_NONE()
    Return 0
    Return 0
End Function
Function NoMagneticFieldSensor__m_onSensorChange_0%(this%)
    Return 0
    Return 0
End Function

