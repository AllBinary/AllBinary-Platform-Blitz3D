; jpackage org.allbinary.game.layer.weapon
; jclass WeaponLayerCircularPool extends AllBinaryLayerCircularPool
Global WeaponLayerCircularPool__sinit% = 0
Function WeaponLayerCircularPool__clinit%()
    If (WeaponLayerCircularPool__sinit <> 0) Then
        Return 0
    EndIf
    WeaponLayerCircularPool__sinit = 1
    AllBinaryLayerCircularPool__clinit()
    Return 0
    Return 0
End Function
Function WeaponLayerCircularPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function WeaponLayerCircularPool__init_0%(this%)
    AllBinaryLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WeaponLayerCircularPool__initFields(this)
    Return 0
    Return 0
End Function
Function WeaponLayerCircularPool__new_0%()
    Local this%
    WeaponLayerCircularPool__clinit()
    this = jnew(jcid_WeaponLayerCircularPool, jsize_WeaponLayerCircularPool)
    WeaponLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WeaponLayerCircularPool__m_getInstanceWeaponLayer_8__pOIIIIIOO%(this%, p_sourceLayerInterface%, p_x%, p_y%, p_z%, p_angle%, p_otherAngle%, p_weaponProperties%, p_scoreable%)
    Local l_sourceLayerInterface%, l_x%, l_y%, l_z%, l_angle%, l_otherAngle%, l_weaponProperties%
    Local l_scoreable%, l_weaponLayer%
    l_sourceLayerInterface = p_sourceLayerInterface
    l_x = p_x
    l_y = p_y
    l_z = p_z
    l_angle = p_angle
    l_otherAngle = p_otherAngle
    l_weaponProperties = p_weaponProperties
    l_scoreable = p_scoreable
    l_weaponLayer = AllBinaryLayerCircularPool__m_getNextInstance_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initXYZ_3__hIII(l_weaponLayer, l_x, l_y, l_z)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_5__hOIIOO__xAllBinaryLayer_int_int_WeaponProperties_ScoreableInterface(l_weaponLayer, l_sourceLayerInterface, l_angle, l_otherAngle, l_weaponProperties, l_scoreable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_weaponLayer
    Return 0
    Return 0
End Function

