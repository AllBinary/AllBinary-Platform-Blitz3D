; jpackage org.allbinary.game.configuration.feature
; jinterface GameFeatureControlledInterface
; jabstract GameFeatureControlledInterface init_1
; jabstract GameFeatureControlledInterface isFeature_0
; jabstract GameFeatureControlledInterface isLoadingLevel_1
Global GameFeatureControlledInterface__sinit% = 0
Function GameFeatureControlledInterface__clinit%()
    If (GameFeatureControlledInterface__sinit <> 0) Then
        Return 0
    EndIf
    GameFeatureControlledInterface__sinit = 1
    Return 0
    Return 0
End Function

