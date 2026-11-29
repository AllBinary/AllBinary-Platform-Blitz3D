; jpackage org.allbinary.game.init
; jclass BasicBuildGameInitializerFactory extends Object implements GameInitializationInterfaceFactoryInterface
Global BasicBuildGameInitializerFactory__sinit% = 0
Global BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY% = 0
Function BasicBuildGameInitializerFactory__sget_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY%()
    BasicBuildGameInitializerFactory__clinit()
    Return BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY
    Return 0
End Function
Function BasicBuildGameInitializerFactory__sset_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY%(v%)
    BasicBuildGameInitializerFactory__clinit()
    BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY = v
    Return v
    Return 0
End Function
Function BasicBuildGameInitializerFactory__clinit%()
    If (BasicBuildGameInitializerFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicBuildGameInitializerFactory__sinit = 1
    Object__clinit()
    BasicBuildGameInitializerFactory__sv_NULL_BASE_BUILD_GMAE_INITIALIZER_FACTORY = BasicBuildGameInitializerFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicBuildGameInitializerFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function BasicBuildGameInitializerFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicBuildGameInitializerFactory__initFields(this)
    Return 0
End Function
Function BasicBuildGameInitializerFactory__new_0%()
    Local this%
    BasicBuildGameInitializerFactory__clinit()
    this = jnew(jcid_BasicBuildGameInitializerFactory, jsize_BasicBuildGameInitializerFactory)
    BasicBuildGameInitializerFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicBuildGameInitializerFactory__m_getInstance_0%(this%)
    Return BaseGameInitialization__sget_NULL_BASE_GAME_INITIALIZATION()
    Return 0
    Return 0
End Function

