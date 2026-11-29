; jpackage org.allbinary.input.gyro
; jclass OrientationData extends Object
; jfield OrientationData ORIENTATION_SENSOR_INPUT ORIENTATION_TYPE
Global OrientationData__sinit% = 0
Global OrientationData__sv_SINGLETON% = 0
Function OrientationData__sget_SINGLETON%()
    OrientationData__clinit()
    Return OrientationData__sv_SINGLETON
    Return 0
End Function
Function OrientationData__sset_SINGLETON%(v%)
    OrientationData__clinit()
    OrientationData__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function OrientationData__clinit%()
    If (OrientationData__sinit <> 0) Then
        Return 0
    EndIf
    OrientationData__sinit = 1
    Object__clinit()
    OrientationData__sv_SINGLETON = OrientationData__new_0()
    Return 0
    Return 0
End Function
Function OrientationData__initFields%(this%)
    OrientationData__uset_ORIENTATION_SENSOR_INPUT(this, jr_str(jls_65ef0be14383b047))
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationData__uset_ORIENTATION_TYPE(this, jr_str(jls_171591150385b8a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function OrientationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    OrientationData__initFields(this)
    Return 0
    Return 0
End Function
Function OrientationData__new_0%()
    Local this%
    OrientationData__clinit()
    this = jnew(jcid_OrientationData, jsize_OrientationData)
    OrientationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function OrientationData__s_getInstance_0%()
    OrientationData__clinit()
    Return OrientationData__sget_SINGLETON()
    Return 0
    Return 0
End Function
; jstr jls_171591150385b8a9 "Orientation Type"
; jstr jls_65ef0be14383b047 "Orientation Sensor Input"

