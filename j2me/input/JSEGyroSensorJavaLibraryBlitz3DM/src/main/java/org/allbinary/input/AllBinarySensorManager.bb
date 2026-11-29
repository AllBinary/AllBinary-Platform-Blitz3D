; jpackage org.allbinary.input
; jclass AllBinarySensorManager extends Object
; jfield AllBinarySensorManager ORIENTATION_SENSOR_INPUT ORIENTATION_TYPE list
Global AllBinarySensorManager__sinit% = 0
Global AllBinarySensorManager__sv_instance% = 0
Function AllBinarySensorManager__sget_instance%()
    AllBinarySensorManager__clinit()
    Return AllBinarySensorManager__sv_instance
    Return 0
End Function
Function AllBinarySensorManager__sset_instance%(v%)
    AllBinarySensorManager__clinit()
    AllBinarySensorManager__sv_instance = v
    Return v
    Return 0
End Function
Function AllBinarySensorManager__clinit%()
    If (AllBinarySensorManager__sinit <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__sinit = 1
    Object__clinit()
    AllBinarySensorManager__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__initFields%(this%)
    AllBinarySensorManager__uset_ORIENTATION_SENSOR_INPUT(this, jr_str(jls_65ef0be14383b047))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__uset_ORIENTATION_TYPE(this, jr_str(jls_171591150385b8a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__s_getInstance_0%()
    AllBinarySensorManager__clinit()
    If (AllBinarySensorManager__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        AllBinarySensorManager__sset_instance(AllBinarySensorManager__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return AllBinarySensorManager__sget_instance()
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinarySensorManager__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__new_0%()
    Local this%
    AllBinarySensorManager__clinit()
    this = jnew(jcid_AllBinarySensorManager, jsize_AllBinarySensorManager)
    AllBinarySensorManager__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinarySensorManager__m_init_0%(this%)
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__m_getSensorNamesList_0%(this%)
    Return AllBinarySensorManager__uget_list(this)
    Return 0
    Return 0
End Function
Function AllBinarySensorManager__m_shutdown_0%(this%)
    Return 0
    Return 0
End Function
; jstr jls_171591150385b8a9 "Orientation Type"
; jstr jls_65ef0be14383b047 "Orientation Sensor Input"

