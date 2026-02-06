package jp.co.ntt_f.ops.client.operation.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.util.HashMap;


/**
 * <p>[概 要] ＭＡＣＳ空調遠隔制御の遠隔制御設定情報マップです。</p>
 * <p>[詳 細] ユニット番号に紐づく
 *            遠隔制御項目、吸込温度設定値、吹出温度設定値を保持するマップです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
final class MACSAirconRemoteCtrlSetupInfoMap extends HashMap {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlSetupInfoMap.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    MACSAirconRemoteCtrlSetupInfoMap() {

        super();
    }


    /**
     * <p>[概 要] 遠隔制御設定情報アイテムをセットします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @param seigyoKomokuCd 遠隔制御項目CD
     * @param ondoSetS 吸込温度設定値
     * @param ondoSetH 吹出温度設定値
     */
    void setRemoteCtrlSetupInfoItem(String unitNo, String seigyoKomokuCd, String ondoSetS,
                    String ondoSetH) {

        super.put(unitNo, new MACSAirconRemoteCtrlSetupInfoItem(seigyoKomokuCd, ondoSetS,
                        ondoSetH));
    }


    /**
     * <p>[概 要] 遠隔制御項目CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @return 遠隔制御項目CD
     */
    String getSeigyoKomokuCd(String unitNo) {

        if (super.get(unitNo) != null) {
            MACSAirconRemoteCtrlSetupInfoItem item = (MACSAirconRemoteCtrlSetupInfoItem) super.get(unitNo);
            return item.getSeigyoKomokuCd();
        }

        return null;
    }


    /**
     * <p>[概 要] 吸込温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @return 吸込温度設定値
     */
    String getOndoSetS(String unitNo) {

        if (super.get(unitNo) != null) {
            MACSAirconRemoteCtrlSetupInfoItem item = (MACSAirconRemoteCtrlSetupInfoItem) super.get(unitNo);
            return item.getOndoSetS();
        }

        return null;
    }


    /**
     * <p>[概 要] 吹出温度設定値を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param unitNo ユニット番号
     * @return 吹出温度設定値
     */
    String getOndoSetH(String unitNo) {

        if (super.get(unitNo) != null) {
            MACSAirconRemoteCtrlSetupInfoItem item = (MACSAirconRemoteCtrlSetupInfoItem) super.get(unitNo);
            return item.getOndoSetH();
        }

        return null;
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御の遠隔制御設定情報アイテムです。</p>
     * <p>[詳 細] 遠隔制御項目、吸込温度設定値、吹出温度設定値を保持するアイテムです。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] J2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.1.1.1 $</p>
     * @author 伊藤 正顕
     */
    private final class MACSAirconRemoteCtrlSetupInfoItem {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: MACSAirconRemoteCtrlSetupInfoMap.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

        /**
         * 遠隔制御項目CDです。
         */
        private String seigyoKomokuCd = null;

        /**
         * 吸込温度設定値です。
         */
        private String ondoSetS = null;

        /**
         * 吹出温度設定値です。
         */
        private String ondoSetH = null;


        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newSeigyoKomokuCd 遠隔制御項目CD
         * @param newOndoSetS 吸込温度設定値
         * @param newOndoSetH 吹出温度設定値
         */
        private MACSAirconRemoteCtrlSetupInfoItem(String newSeigyoKomokuCd,
                        String newOndoSetS, String newOndoSetH) {

            this.seigyoKomokuCd = newSeigyoKomokuCd;
            this.ondoSetS = newOndoSetS;
            this.ondoSetH = newOndoSetH;
        }


        /**
         * <p>[概 要] 遠隔制御項目CDを返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 遠隔制御項目CD
         */
        protected String getSeigyoKomokuCd() {

            return seigyoKomokuCd;
        }


        /**
         * <p>[概 要] 吸込温度設定値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 吸込温度設定値
         */
        protected String getOndoSetS() {

            return ondoSetS;
        }


        /**
         * <p>[概 要] 吹出温度設定値を返します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @return 吹出温度設定値
         */
        protected String getOndoSetH() {

            return ondoSetH;
        }

    }
}

/*
 * $Log: MACSAirconRemoteCtrlSetupInfoMap.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */