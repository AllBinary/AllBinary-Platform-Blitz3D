; jpackage org.allbinary.game.layer.weapon
; jclass WeaponLayerArrayLayerCircularStaticPool extends Object
; jfield WeaponLayerArrayLayerCircularStaticPool MAX circularIndexUtil WEAPONLAYER_ARRAY TWO_WEAPONLAYER_ARRAY THREE_WEAPONLAYER_ARRAY
Global WeaponLayerArrayLayerCircularStaticPool__sinit% = 0
Global WeaponLayerArrayLayerCircularStaticPool__sv_instance% = 0
Function WeaponLayerArrayLayerCircularStaticPool__sget_instance%()
    WeaponLayerArrayLayerCircularStaticPool__clinit()
    Return WeaponLayerArrayLayerCircularStaticPool__sv_instance
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__sset_instance%(v%)
    WeaponLayerArrayLayerCircularStaticPool__clinit()
    WeaponLayerArrayLayerCircularStaticPool__sv_instance = v
    Return v
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__clinit%()
    If (WeaponLayerArrayLayerCircularStaticPool__sinit <> 0) Then
        Return 0
    EndIf
    WeaponLayerArrayLayerCircularStaticPool__sinit = 1
    Object__clinit()
    WeaponLayerArrayLayerCircularStaticPool__sv_instance = WeaponLayerArrayLayerCircularStaticPool__new_0()
    Return 0
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__initFields%(this%)
    WeaponLayerArrayLayerCircularStaticPool__uset_MAX(this, 5)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayerArrayLayerCircularStaticPool__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(WeaponLayerArrayLayerCircularStaticPool__uget_MAX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayerArrayLayerCircularStaticPool__uset_WEAPONLAYER_ARRAY(this, jr_newArray((WeaponLayerArrayLayerCircularStaticPool__uget_MAX(this) * 2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayerArrayLayerCircularStaticPool__uset_TWO_WEAPONLAYER_ARRAY(this, jr_newArray(WeaponLayerArrayLayerCircularStaticPool__uget_MAX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayerArrayLayerCircularStaticPool__uset_THREE_WEAPONLAYER_ARRAY(this, jr_newArray(WeaponLayerArrayLayerCircularStaticPool__uget_MAX(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return WeaponLayerArrayLayerCircularStaticPool__initFields(this)
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__new_0%()
    Local this%
    WeaponLayerArrayLayerCircularStaticPool__clinit()
    this = jnew(jcid_WeaponLayerArrayLayerCircularStaticPool, jsize_WeaponLayerArrayLayerCircularStaticPool)
    WeaponLayerArrayLayerCircularStaticPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__s_getInstance_0%()
    WeaponLayerArrayLayerCircularStaticPool__clinit()
    Return WeaponLayerArrayLayerCircularStaticPool__sget_instance()
    Return 0
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__m_init_0%(this%)
    Local l_index%, jfirst_N72117%
    l_index = 0
    jfirst_N72117 = 1
    Repeat
        If (Not jfirst_N72117) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72117 = 0
        If (Not (l_index < WeaponLayerArrayLayerCircularStaticPool__uget_MAX(this))) Then
            Exit
        EndIf
        jr_aset(WeaponLayerArrayLayerCircularStaticPool__uget_WEAPONLAYER_ARRAY(this), l_index, jr_newArray(1))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(WeaponLayerArrayLayerCircularStaticPool__uget_TWO_WEAPONLAYER_ARRAY(this), l_index, jr_newArray(2))
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(WeaponLayerArrayLayerCircularStaticPool__uget_THREE_WEAPONLAYER_ARRAY(this), l_index, jr_newArray(3))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayerArrayLayerCircularStaticPool__uset_WEAPONLAYER_ARRAY(this, WeaponLayerArrayLayerCircularStaticPool__uget_WEAPONLAYER_ARRAY(this))
    WeaponLayerArrayLayerCircularStaticPool__uset_TWO_WEAPONLAYER_ARRAY(this, WeaponLayerArrayLayerCircularStaticPool__uget_TWO_WEAPONLAYER_ARRAY(this))
    WeaponLayerArrayLayerCircularStaticPool__uset_THREE_WEAPONLAYER_ARRAY(this, WeaponLayerArrayLayerCircularStaticPool__uget_THREE_WEAPONLAYER_ARRAY(this))
    Return 0
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__m_getWeaponLayerArrays_1__pI%(this%, p_size%)
    Local l_size%
    l_size = p_size
    If (l_size = 1) Then
        Return WeaponLayerArrayLayerCircularStaticPool__uget_WEAPONLAYER_ARRAY(this)
    ElseIf (l_size = 2) Then
        Return WeaponLayerArrayLayerCircularStaticPool__uget_TWO_WEAPONLAYER_ARRAY(this)
    ElseIf (l_size = 3) Then
        Return WeaponLayerArrayLayerCircularStaticPool__uget_THREE_WEAPONLAYER_ARRAY(this)
    EndIf
    jthrow(RuntimeException__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function WeaponLayerArrayLayerCircularStaticPool__m_getInstanceArray_1__pI%(this%, p_size%)
    Local l_size%, l_weaponLayerArray%
    l_size = p_size
    l_weaponLayerArray = jr_aget(jm_getWeaponLayerArrays_1__hI(this, l_size), jm_getIndex_0(WeaponLayerArrayLayerCircularStaticPool__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(WeaponLayerArrayLayerCircularStaticPool__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_weaponLayerArray
    Return 0
    Return 0
End Function

