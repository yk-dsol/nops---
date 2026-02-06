package jp.co.ntt_f.ops.mediation.common.util.misc;

import java.math.BigDecimal;

import jp.co.ntt_f.ops.message.eis.node.group.WattmeterMeasReplyResultInfoGroup;
import jp.co.ntt_f.ops.message.eis.node.group.WattmeterMeasReplyResultInfoGroupList;
import jp.co.ntt_f.ops.message.eis.node.items.Denryku;
import jp.co.ntt_f.ops.message.eis.node.items.KeisokuErrCd;
import jp.co.ntt_f.ops.message.eis.node.items.SensorChNo;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 計測値変換取得クラスです。</p>
 * <p>[詳 細] 計測値変換取得を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>[履 歴] 2006/3/28 CWK2-0021 SI4 対応。
 *            2006/3/28 CWK2-0003 SI4 対応。
 *            2006/5/15 CWK2-0111 FC 対応。
 *            2006/5/22 CWK2-0112 FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田中 謙司
 * @author 2006/3/28 藤本 薫 CWK2-0021 SI4 バグ修正
 * @author 2006/3/28 梅崎 聡 CWK2-0003 SI4 バグ修正
 * @author 2006/5/15 梅崎 聡 CWK2-0111 FC バグ修正
 * @author 2006/5/22 野崎 啓史 CWK2-0112 FC バグ修正
 */
public class MeasValChgGet {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MeasValChgGet.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(MeasValChgGet.class);

    /**
     * 変換後計測値です。
     */
    private BigDecimal chgaftermeasval = null;

    /**
     * 電力量計測値です。
     */
    private BigDecimal wattmetermeasval = null;

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "MeasValChgGet";

    /**
     * エラーチェック値です。
     */
    private static final String CHECK = "0x03FF";

    /**
     * 有効桁数です。
     */
    private static final int KETA4 = 4;

    /**
     * 有効桁数です。
     */
    private static final int KETA5 = 5;

    /**
     * 有効桁数です。
     */
    private static final int YUKOKETA2 = 2;

    /**
     * 有効桁数です。
     */
    private static final int YUKOKETA6 = 6;

    /**
     * １６進数指定値です。
     */
    private static final int HEX = 16;

    /**
     * １０ビットマスク値です。
     */
    private static final int MSK10 = 0x03FF;

    /**
     * ４ビットマスク値です。
     */
    private static final int MSK4 = 0x0F;

    /**
     * ４ビットシフト値です。
     */
    private static final int SFT4 = 4;

    /**
     * 計測値算出用の定数値です。
     */
    private static final double MULTI1 = 6.5;

    /**
     * 計測値算出用の定数値です。
     */
    private static final double DIVID1 = 1023.0;

    /**
     * 計測値算出用の定数値です。
     */
    private static final double DIVID2 = 60.0;

    /**
     * 電力量計測値の文字列長です。
     */
    private static final int STRLEN = 10;

    /**
     * 電力量計測値の最大値です。
     */
    private static final long DENRYKU_MAX = Long.decode("0x01869F").longValue();

    // CWK2-0111 FC 削除開始
//  /**
//   * 通知内容が「0」をあらわす計測値です。
//   */
//   private static final long MEASVAL_ZERO = 0L;
    // CWK2-0111 FC 削除終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MeasValChgGet() {

    }


    /**
     * <p>[概 要] 計測情報を変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newkeisokutansisbtcd 計測種別
     * @param newbairitu 倍率
     * @param newhosei 補正値
     * @param newkyokusei 極性
     * @param newmeasval 計測値
     * @return ret 処理結果
     */
    public int chgMeasInfo(int newkeisokutansisbtcd, BigDecimal newbairitu,
                    BigDecimal newhosei, String newkyokusei, String newmeasval) {

        //計測値のデコード
        long ldec = Long.decode(newmeasval).longValue();
        String measval = Long.toHexString(ldec);

        //計測値のチェック
        long lcheck = Long.decode(CHECK).longValue();
        String scheck = Long.toHexString(lcheck);
        if (measval.equals(scheck)) {
            //計測値が0x03FFの場合、計測不能エラーとする
            return KeisokuErrCdConstants.MEASUREMENT_BAD;
        // CWK2-0111 FC 削除開始
//      } else if (ldec == MEASVAL_ZERO) {
//          //計測値が0で通知された場合、変換後計測値に0をセットし、正常とする
//          chgaftermeasval = new BigDecimal(MEASVAL_ZERO);
//          return KeisokuErrCdConstants.NORMAL;
        // CWK2-0111 FC 削除終了
        }

        //計測値の下位10ビットを有効とするシフト演算を行う
        int imeasval = Integer.parseInt(measval, HEX);
        imeasval = imeasval & MSK10;
        Integer integermeasval = new Integer(imeasval);
        BigDecimal bigmeasval = new BigDecimal(integermeasval.doubleValue());
        BigDecimal chgmeasval = null;

        if (newkeisokutansisbtcd == 1) {
            //一般計測端子の計算の場合

            //計測値を算出する
            BigDecimal cns1 = new BigDecimal(MULTI1);
            BigDecimal cns2 = new BigDecimal(DIVID1);
            chgmeasval = cns1.multiply(newbairitu).multiply(bigmeasval).divide(cns2,
                            YUKOKETA6, 1).add(newhosei);

            //計算結果の整数部が５桁以上の場合は計測値異常とする
            BigDecimal seisu = chgmeasval.setScale(0, 1);
            String sketa = Integer.toString(Math.abs(seisu.intValue()));
            if (sketa.length() >= KETA5) {
                return KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE;
            }

            //計算結果がマイナスで且つ極性がマイナスの場合、計測値異常とする
            if (chgmeasval.signum() == -1) {
                if (newkyokusei.equals("1")) {
                    return KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE;
                }
            }

            // CWK2-0021 SI4 修正開始
            //計算結果に極性を付与する
            // if (newkyokusei.equals("1")) {
            //     double dbchgaftermeasval = chgmeasval.doubleValue();
            //     dbchgaftermeasval = dbchgaftermeasval * -1;
            //     chgaftermeasval = new BigDecimal(dbchgaftermeasval);
            // } else {
            //     chgaftermeasval = chgmeasval;
            // }
            chgaftermeasval = chgmeasval;
            // CWK2-0021 SI4 修正終了

            //スケールを設定する
            chgaftermeasval = chgaftermeasval.setScale(YUKOKETA6, BigDecimal.ROUND_DOWN);

        } else {
            //時間端子の計算の場合

            //計測値を算出する。
            BigDecimal cns4 = new BigDecimal(DIVID2);

            // まず補正値を足す(この際、小数点以下は切り捨てとする)
            BigDecimal hoseigo = newbairitu.multiply(bigmeasval).add(newhosei).divide(new BigDecimal(1), 0, 1);

            // 整数部を出す
            BigDecimal seisu = hoseigo.divide(cns4, 0, 1);

            // 小数部を出す
            BigDecimal syosu = hoseigo.subtract(seisu.multiply(cns4));

            // 時間を出す
            chgmeasval = seisu.add(syosu.movePointLeft(2));

            //計算結果の整数部が４桁以上の場合は計測値異常とする。
            String sketa = Integer.toString(Math.abs(seisu.intValue()));
            if (sketa.length() >= KETA4) {
                return KeisokuErrCdConstants.MEASUREMENT_VALUE_TROUBLE;
            }

            //スケールを設定する
            // CWK2-0112FC 修正開始
            // chgaftermeasval = chgmeasval.setScale(YUKOKETA2, BigDecimal.ROUND_DOWN);
            chgaftermeasval = hoseigo;
            // CWK2-0112FC 修正終了
        }
        //正常終了
        return KeisokuErrCdConstants.NORMAL;
    }


    /**
     * <p>[概 要] 変換後計測値を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return chgaftermeasval 変換後計測値
     */
    public BigDecimal getchgaftermeasval() {

        return chgaftermeasval;
    }


    /**
     * <p>[概 要] 電力計測値をビット変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newwattmetermeasinfo 電力量計測情報
     * @return WattmeterMeasReplyResultInfoGroupList 電力量計測値
     */
    public WattmeterMeasReplyResultInfoGroupList chgWattmeterMeasVal(
                    byte[] newwattmetermeasinfo) {

        int i = 0;
        int id0 = 0;
        int id1 = 0;
        int id2 = 0;
        int id3 = 0;
        int id4 = 0;
        long ldall = 0L;

        WattmeterMeasReplyResultInfoGroupList grouplist = new WattmeterMeasReplyResultInfoGroupList();
        WattmeterMeasReplyResultInfoGroup group = new WattmeterMeasReplyResultInfoGroup();

        while (i < 64) {

            id0 = newwattmetermeasinfo[5 * i + 0];
            id1 = newwattmetermeasinfo[5 * i + 1];
            id2 = newwattmetermeasinfo[5 * i + 2];
            id3 = newwattmetermeasinfo[5 * i + 3];
            id4 = newwattmetermeasinfo[5 * i + 4];

            //下位４ビットの抽出
            id0 = id0 & MSK4;
            id1 = id1 & MSK4;
            id2 = id2 & MSK4;
            id3 = id3 & MSK4;
            id4 = id4 & MSK4;

//          下位４ビットのシフト
            // CWK2-0003 SI4 修正開始
//          id0 = id0 * 1;
//          id1 = id1 * 10;
//          id2 = id2 * 100;
//          id3 = id3 * 1000;
//          id4 = id4 * 10000;
            id1 = id1 << SFT4;
            id2 = id2 << (SFT4 + SFT4);
            id3 = id3 << (SFT4 + SFT4 + SFT4);
            id4 = id4 << (SFT4 + SFT4 + SFT4 + SFT4);
            // CWK2-0003 SI4 修正終了

//          電力計測値を算出する
            ldall = (id0 + id1 + id2 + id3 + id4);

            if (ldall > DENRYKU_MAX) {
                //電力計測値変換不能の場合
                group.setSensorChNo(new SensorChNo((short) (i + 1)));
                group.setKeisokuErrCd(KeisokuErrCd.MEAS_VAL_TRBL);
                group.setDenryku(Denryku.NULL);
            } else {
                //電力計測値変換可能の場合
                group.setSensorChNo(new SensorChNo((short) (i + 1)));
                group.setKeisokuErrCd(KeisokuErrCd.NORMAL);
                group.setDenryku(new Denryku(ldall));
            }

            grouplist.add(group);
            group = new WattmeterMeasReplyResultInfoGroup();
            i++;
        }

        return grouplist;
    }
}

/*
 * $Log: MeasValChgGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */

