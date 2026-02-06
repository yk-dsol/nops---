package jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuErrCdConstants;
import jp.co.ntt_f.ops.common.constants.KeisokuTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//v2_2-28 追加行
import jp.co.ntt_f.ops.common.constants.SetteiJyotaisbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.AlarmInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.DispEquipInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.regintmeasdisp.ListInfoBO;

/**
 * <p>[概 要] 画面表示形式の文字列作成クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/03/30 CWK2-0176PT 対応。</p>
 * <p>[履 歴] 2006/05/23 CWK2-0120FC 対応。</p>
 * <p>[履 歴] 2006/07/04 CWK2-0243PT2 対応。</p>
 * <p>[履 歴] 2007/01/22 v2_2-15,28 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 福井 紀隆
 * @author 2006/03/30 伊藤正顕 CWK2-0176PT 故障改修
 * @author 2006/05/23 伊藤正顕 CWK2-0120FC 故障改修
 * @author 2006/07/04 伊藤 正顕 CWK2-0243PT2 故障改修
 * @author 2007/01/22 重井 真 v2_2-15,28 変更
 */
final class TextHelper {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TextHelper.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 監視収容状態（Ｍ系異常）です。
     */
    static final int MONITOR_RECEPT_STAT_M = 1;

    /**
     * 監視収容状態（試験中）です。
     */
    static final int MONITOR_RECEPT_STAT_TEST = 2;

    /**
     * 監視収容状態（業務規制）です。
     */
    static final int MONITOR_RECEPT_STAT_RGLT = 3;

    /**
     * 監視収容状態（通信異常）です。
     */
    static final int MONITOR_RECEPT_STAT_COMMTRBL = 9;

    /**
     * 監視収容状態（警報マスク中）です。
     */
    static final int EQUIP_STAT_STAT_MASK = 1;

    /**
     * 監視収容状態（試験中）です。
     */
    static final int EQUIP_STAT_STAT_TEST = 2;

    /**
     * 監視収容状態（新設中）です。
     */
    static final int EQUIP_STAT_STAT_NEW = 3;

    /**
     * ビルランクリスト情報です。
     */
    private ListInfoBO[] blrankListInfoBO;

    /**
     * 監視収容状態リスト情報です。
     */
    private ListInfoBO[] monitorReceptStatListInfoBO;

    /**
     * 設備状態リスト情報です。
     */
    private ListInfoBO[] equipStatListInfoBO;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBlrankListInfoBO ビルランクリスト情報
     * @param newMonitorReceptStatListInfoBO 監視収容状態リスト情報
     * @param newEquipStatListInfoBO 設備状態リスト情報
     */
    public TextHelper(ListInfoBO[] newBlrankListInfoBO,
        ListInfoBO[] newMonitorReceptStatListInfoBO,
        ListInfoBO[] newEquipStatListInfoBO) {

        blrankListInfoBO = newBlrankListInfoBO;
        monitorReceptStatListInfoBO = newMonitorReceptStatListInfoBO;
        equipStatListInfoBO = newEquipStatListInfoBO;
    }

    /**
     * <p>[概 要] ビルランクとビル名称を編集したビルテキストフィールドに設定する文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blrankCd ビルランクＣＤ
     * @param billNm ビル名称
     * @return ビルテキストフィールドに設定する文字列
     */
    String createBillText(int blrankCd, String billNm) {

        StringBuffer sb = new StringBuffer();
        int length = blrankListInfoBO.length;
        //CWK2-0243PT2 追加開始
        String blrank = null;
        //CWK2-0243PT2 追加終了
        for (int i = 0; i < length; i++) {
            //CWK2-0243PT2 追加開始
            blrank = "";
            //CWK2-0243PT2 追加終了
            if (blrankListInfoBO[i].getCd() == blrankCd) {
                if (blrankListInfoBO[i].getNm() != null
                    && !blrankListInfoBO[i].getNm().equals("　")) {
                    //CWK2-0243PT2 修正開始
                    //sb.append(blrankListInfoBO[i].getNm());
                    blrank = blrankListInfoBO[i].getNm();
                    //CWK2-0243PT2 修正終了
                }
                break;
            //CWK2-0243 追加開始
            } else {
                blrank = "？";
            //CWK2-0243 追加終了
            }
        }
        //CWK2-0243 追加開始
        sb.append(blrank);
        //CWK2-0243 追加終了

        if (billNm == null) {

            sb.append("？？？？？？？？？？？？");
        } else {
            sb.append(billNm);
        }
        return sb.toString();
    }

    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blrankCd ビルランクＣＤ
     * @return ビルランク
     */
    String getBlrank(int blrankCd) {

        int length = blrankListInfoBO.length;
        for (int i = 0; i < length; i++) {
            if (blrankListInfoBO[i].getCd() == blrankCd) {
                if (blrankListInfoBO[i].getNm() != null) {
                    if (blrankListInfoBO[i].getNm().equals("　")) {
                        return "";
                    } else {
                        return blrankListInfoBO[i].getNm();
                    }

                }

            }
        }
        return "？";
    }

    /**
     * <p>[概 要] ビルランクを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param blrankCd ビルランクＣＤ
     * @return ビルランク
     */
    String getPlainBlrank(int blrankCd) {

        int length = blrankListInfoBO.length;
        for (int i = 0; i < length; i++) {
            if (blrankListInfoBO[i].getCd() == blrankCd) {
                if (blrankListInfoBO[i].getNm() != null) {
                    return blrankListInfoBO[i].getNm();
                }
            }
        }
        return "？";
    }

    /**
     * <p>[概 要] 監視収容状態ＣＤから監視収容状態テキストフィールドに設定する文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param monitorReceptStatCd 監視収容状態ＣＤ
     * @return 監視収容状態テキストフィールドに設定する文字列
     */
    String createMonitorReceptStatText(int monitorReceptStatCd) {

        int length = monitorReceptStatListInfoBO.length;
        for (int i = 0; i < length; i++) {
            if (monitorReceptStatListInfoBO[i].getCd() == monitorReceptStatCd) {
                if (monitorReceptStatListInfoBO[i].getNm() != null) {
                    return monitorReceptStatListInfoBO[i].getNm();
                } else {
                    break;
                }
            }
        }
        return "null";
    }

    /**
     * <p>[概 要] 設備状態ＣＤから設備状態テキストフィールドに設定する文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param equipStatCd 設備状態ＣＤ
     * @return 設備状態テキストフィールドに設定する文字列
     */
    String createEquipStatText(int equipStatCd) {

        int length = equipStatListInfoBO.length;
        for (int i = 0; i < length; i++) {
            if (equipStatListInfoBO[i].getCd() == equipStatCd) {
                if (equipStatListInfoBO[i].getNm() != null) {
                    return equipStatListInfoBO[i].getNm();
                } else {
                    break;
                }
            }
        }
        return "null";
    }

    /**
     * <p>[概 要] 表示装置情報から設備・号器ドロップダウンリストに設定する文字列に設定する文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dispEquipInfo 表示装置情報
     * @return 設備・号器ドロップダウンリストに設定する文字列
     */
    static String createEquipGokiText(DispEquipInfoBO dispEquipInfo) {

        StringBuffer sb = new StringBuffer();
        sb.append(dispEquipInfo.getDivNm1());
        // 31バイト空けず、" "のみ
        sb.append(" ");
        // null の場合は "－" は表示しない
        sb.append(dispEquipInfo.getDivNm2() == null ? "" : dispEquipInfo
            .getDivNm2());

        if (dispEquipInfo.getGoki() != NullValueConstants.INT_NULL) {
            // 62バイト目まで " " を右詰 号器を 4 バイト " " を左詰
            return StringUtil.rightPadding(sb.toString(), " ", 62)
                + StringUtil.leftPadding(String
                    .valueOf(dispEquipInfo.getGoki()), " ", 4);
        }

        return sb.toString();
    }

    /**
     * <p>[概 要] ビルテキストフィールドに表示させるツールチップテキストを作成し
     *            その文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billKnm ビル読み仮名
     * @param sisnkaiNm 資産管理会社（ビル）
     * @return ビルテキストフィールドに表示させるツールチップテキスト
     */
    static String createBillToolTipText(String billKnm, String sisnkaiNm) {

        StringBuffer tooltipText = new StringBuffer();

        tooltipText.append(ClientUtil.TOOL_TIP_HEAD_TEXT);

        tooltipText.append("ビル読み仮名　　：");

        if (billKnm != null) {
            tooltipText.append(billKnm);
        } else {
            tooltipText.append("－");
        }
        tooltipText.append("<br>");
        tooltipText.append("ビル資産管理会社：");

        if (sisnkaiNm != null) {
            tooltipText.append(sisnkaiNm);
        }

        tooltipText.append(ClientUtil.TOOL_TIP_FOOT_TEXT);

        return tooltipText.toString();
    }

    /**
     * <p>[概 要] 警報情報の計測値、設定値の文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiIfCd 装置IFCD
     * @param keihoSibtCd 警報識別CD
     * @param keisokutansisbtCd 計測端子種別CD
     * @param kyokusei 極性
     * @param value 計測値、設定値の値
     * @return 計測値、設定値の文字列
     */
    static String createAlarmValue(int sotiIfCd, int keihoSibtCd,
        int keisokutansisbtCd, String kyokusei, BigDecimal value) {

        if (value == null) {
            return "－";
        }

        switch (keihoSibtCd) {
        case KeihoSibtCdConstants.MEAS_THRESHOLD:
            // 警報識別CDが計測しきい値警報の場合
            if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.GENERAL) {
                // 計測端子種別ＣＤが一般の計測値の場合
                switch (sotiIfCd) {
                case SotiIfCdConstants.SNMP:
                    // 設備I/F種別がSNMPの場合
                    StringBuffer sb = new StringBuffer();
                    sb.append(formatGeneralByAlarmInfoValueSnmp(kyokusei,
                            value));
                    return sb.toString();
                default:
                    // 設備I/F種別がSNMP以外の場合
                    sb = new StringBuffer();
                    sb.append(formatGeneralByAlarmInfoValue(kyokusei, 3,
                            value));
                    return sb.toString();
                }
            } else if (keisokutansisbtCd == KeisokuTansiSbtCdConstants.TIME) {
                // 計測端子種別ＣＤが時間の計測値の場合
                switch (sotiIfCd) {
                case SotiIfCdConstants.SNMP:
                    // 設備I/F種別がSNMPの場合
                    StringBuffer sb = new StringBuffer();
                    sb.append(formatTimeByAlarmInfoValue(kyokusei, value));
                    return sb.toString();
                default:
                    // 設備I/F種別がSNMP以外の場合
                    sb = new StringBuffer();
                    sb.append(formatTimeByAlarmInfoValue(kyokusei, value));
                    return sb.toString();
                }
            }
        case KeihoSibtCdConstants.TIME_THRESHOLD:
            // 警報識別CDが時間しきい値警報の場合
            switch (sotiIfCd) {
            case SotiIfCdConstants.SNMP:
                // 設備I/F種別がSNMPの場合
                StringBuffer sb = new StringBuffer();
                sb.append(formatTimeByAlarmInfoValue(kyokusei, value));
                return sb.toString();
            default:
                // 設備I/F種別がSNMP以外の場合
                sb = new StringBuffer();
                sb.append(formatTimeByAlarmInfoValue(kyokusei, value));
                return sb.toString();
            }
        default:
            return null;
        }
    }

    /**
     * <p>[概 要] 計測値、設定値の文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiIfCd 装置IFCD
     * @param kyokusei 極性
     * @param keisokutansisbtCd 計測単位種別CD
     * @param value 計測値、設定値の値
     * @return 計測値、設定値の文字列
     */
    //CWK2-0176PT 修正開始
    //static String createMeasValue(int sotiIfCd, int keisokutansisbtCd,
    //  BigDecimal value) {
    static String createMeasValue(int sotiIfCd, String kyokusei, int keisokutansisbtCd,
        BigDecimal value) {
    //CWK2-0176PT 修正終了

      if (value == null) {
          return "－";
      }

      switch (keisokutansisbtCd) {
        case KeisokuTansiSbtCdConstants.GENERAL:
          // 計測端子種別が一般の場合
          switch (sotiIfCd) {
          case SotiIfCdConstants.SNMP:
              // 設備I/F種別がSNMPの場合
              StringBuffer sb = new StringBuffer();
              //CWK2-0176PT 行修正
              //sb.append(formatGeneralByMeasInfoValueSnmp(value));
              sb.append(formatGeneralByAlarmInfoValueSnmp(kyokusei, value));
              return sb.toString();
          default:
              // 設備I/F種別がSNMP以外の場合
              sb = new StringBuffer();
              //CWK2-0176PT 行修正
              //sb.append(formatGeneralByMeasInfoValue(3, value));
              sb.append(formatGeneralByAlarmInfoValue(kyokusei, 3, value));
              return sb.toString();
          }
        case KeisokuTansiSbtCdConstants.TIME:
            // 計測端子種別が時間の場合
            switch (sotiIfCd) {
            case SotiIfCdConstants.SNMP:
                // 設備I/F種別がSNMPの場合
                StringBuffer sb = new StringBuffer();
                //CWK2-0120FC 修正開始
                //sb.append(formatTimeByMeasInfoValue(value));
                sb.append(formatTimeByAlarmInfoValue(kyokusei, value));
                //CWK2-0120FC 修正終了
                return sb.toString();
            default:
                // 設備I/F種別がSNMP以外の場合
                sb = new StringBuffer();
                //CWK2-0120FC 修正開始
                //sb.append(formatTimeByMeasInfoValue(value));
                sb.append(formatTimeByAlarmInfoValue(kyokusei, value));
                //CWK2-0120FC 修正終了
                return sb.toString();
            }
        default:
            return "";
        }
    }

    /**
     * <p>[概 要] 値を /60 にした数値を 時間(H), %60にした数値を分(M)とし
     *            [極性H:MM] のフォーマットした文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kyokusei 極性(" ", "-", 又は null)
     * @param value 値(正数又は負数の値)
     * @return 文字列
     */
    static String formatTimeByAlarmInfoValue(String kyokusei, BigDecimal value) {

        long longValue = value.abs().longValue();
        int hour = (int) (longValue / 60);
        int mi = Math.abs((int) (longValue % 60));
        String strValue = hour + ":"
            + StringUtil.leftPadding(String.valueOf(mi), "0", 2);
        if (value.signum() < 0) {
            strValue = "-" + strValue;
        }
        if (kyokusei != null && !kyokusei.equals(" ")) {
            return kyokusei + strValue;
        } else {
            return strValue;
        }
    }

    /**
     * <p>[概 要] 値を整数の数値を 時間(H), 小数点にした数値を分(M)とし
     *            [H:MM] のフォーマットした文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0120FC 故障対応により削除。</p>
     * @param value 値
     * @return 文字列
     */
//    static String formatTimeByMeasInfoValue(BigDecimal value) {
//
//        BigDecimal hour = value.divide(new BigDecimal(1), 0,
//            BigDecimal.ROUND_DOWN).abs();
//        BigDecimal minutes = value.abs().subtract(hour).multiply(
//            new BigDecimal(100)).divide(
//                new BigDecimal(1), 0, BigDecimal.ROUND_DOWN);
//        return (value.signum() < 0 ? "-" : "") + hour.toString() + ":"
//            + StringUtil.leftPadding(minutes.toString(), "0", 2);
//    }

    /**
     * <p>[概 要] 設備I/F種別がSNMPの以外場合の値を数値（0.scale）出力編集のフォーマットの文字列を作成し返します。</p>
     * <p>[詳 細] 値が負数となり極性に "-" となる場合は "--####.###" と
     *            極性の符号が重複する可能性があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kyokusei 極性(" ", "-", 又は null)
     * @param scale 出力編集の scale
     * @param value 値(正数又は負数の値)
     * @return 文字列
     */
    static String formatGeneralByAlarmInfoValue(String kyokusei,
        int scale, BigDecimal value) {

        if (kyokusei != null && !kyokusei.equals(" ")) {
            return kyokusei + value.divide(new BigDecimal(1), scale, BigDecimal.ROUND_DOWN)
            .toString();
        } else {
            return value.divide(new BigDecimal(1), scale, BigDecimal.ROUND_DOWN)
            .toString();
        }
    }

    /**
     * <p>[概 要] 設備I/F種別がSNMPの場合の値を数値（極性を含む８桁）出力編集のフォーマットの文字列を作成し返します。</p>
     * <p>[詳 細] 値が負数となり極性に "-" となる場合は "--####.#" と
     *            極性の符号が重複する可能性があります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kyokusei 極性(" ", "-", 又は null)
     * @param value 値(正数又は負数の値)
     * @return 文字列
     */
    static String formatGeneralByAlarmInfoValueSnmp(String kyokusei,
        BigDecimal value) {
        // ・計測値に極性を文字連結する。
        // ・極性が付いた計算値を、極性を含む８桁に編集する。
        // 有効桁外は切捨て。
        // ・８桁編集された計測値に計測単位を文字連結する。（定間隔計測値は極性の連結不要）
        String strValue = value.toString();
        if (kyokusei != null && !kyokusei.equals(" ")) {
            // 値が負数の場合
            strValue = kyokusei + strValue;
        }
        int length = strValue.length();
        if (8 < length) {
            int comma = strValue.indexOf('.');
            if (comma < 0) {
                strValue = strValue.substring(0, 8);
            } else if (comma == 7) {
                strValue = strValue.substring(0, 7);
            } else if (7 < comma) {
                strValue = strValue.substring(0, 8);
            } else {
                strValue = strValue.substring(0, 8);
            }
        }
        return strValue;
    }

    /**
     * <p>[概 要] 設備I/F種別がSNMPの以外場合の値を数値（0.scale）出力編集のフォーマットの文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0176PT対応により削除。</p>
     * @param scale 出力編集の scale
     * @param value 値(正数又は負数の値)
     * @return 文字列
     */
//    static String formatGeneralByMeasInfoValue(int scale, BigDecimal value) {
//
//        return value.divide(new BigDecimal(1), scale, BigDecimal.ROUND_DOWN)
//            .toString();
//    }

    /**
     * <p>[概 要] 設備I/F種別がSNMPの場合の値を数値（８桁）出力編集のフォーマットの文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0176PT対応により削除。</p>
     * @param value 値(正数又は負数の値)
     * @return 文字列
     */
//    static String formatGeneralByMeasInfoValueSnmp(BigDecimal value) {
//
//        return formatGeneralByAlarmInfoValueSnmp(value.signum() < 0 ? "-" : " ",
//            value.abs());
//    }

    /**
     * <p>[概 要] テーブル行「計測値、設定値」に設定する計測値、設定値の文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dispEquipInfo 表示装置情報
     * @param alarmInfo 計測値、設定値
     * @return 計測値、設定値の文字列
     */
    static String createAlarmInfo(DispEquipInfoBO dispEquipInfo,
        AlarmInfoBO alarmInfo) {

        StringBuffer sbAlarmInfoValue = new StringBuffer();
        if (alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
            && alarmInfo.getKeisokuErrCd() != KeisokuErrCdConstants.NORMAL) {
            sbAlarmInfoValue.append(alarmInfo.getKeisokuErrNm());
        } else {
            sbAlarmInfoValue.append(createAlarmValue(dispEquipInfo
                .getSotiIfCd(), alarmInfo.getKeihoSibtCd(), alarmInfo
                .getKeisokutansisbtCd(), alarmInfo.getKyokusei(), alarmInfo
                .getSetteisbt1()));

            sbAlarmInfoValue.append(" ／ ");

            //v2_2-28 変更開始
            //sbAlarmInfoValue.append(createAlarmValue(dispEquipInfo
            //    .getSotiIfCd(), alarmInfo.getKeihoSibtCd(), alarmInfo
            //    .getKeisokutansisbtCd(), alarmInfo.getKyokusei(), alarmInfo
            //    .getSetteisbt2()));
            if ((alarmInfo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD)
                && (alarmInfo.getSetteiJyotaiSbtCd() == SetteiJyotaisbtCdConstants.DATA_MAKING)) {
                // 計測しきい値、かつ設定値状態識別CDが「データ作成中」の場合は
                // 汎用コードマスタに登録されている設定値状態識別名称を表示する
                sbAlarmInfoValue.append(alarmInfo.getSetteiJyotaiSbtNm());
            } else {
                // 時間しきい値、または計測しきい値、かつ設定値状態識別CDが
                //「データ作成中」以外の場合は設定値を表示する
                sbAlarmInfoValue.append(createAlarmValue(dispEquipInfo
                    .getSotiIfCd(), alarmInfo.getKeihoSibtCd(), alarmInfo
                    .getKeisokutansisbtCd(), alarmInfo.getKyokusei(), alarmInfo
                    .getSetteisbt2()));
            }
            //v2_2-28 変更終了

            sbAlarmInfoValue.append("　");

            sbAlarmInfoValue.append(alarmInfo.getKeisokutaniNm());

        }
        return sbAlarmInfoValue.toString();
    }

    /**
     * <p>[概 要] 指定された値（分）から "ZZ9時間99分" のフォーマットに変換した文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param l 指定された値（分）
     * @return "ZZ9時間99分"のフォーマットに変換した文字列
     */
    static String formatTime(long l) {

        if (l < 0) {
            l = 0;
        }
        StringBuffer time = new StringBuffer();
        int temp = (int) (l / 60);
        time.append(String.valueOf(temp));
        time.append("時間");
        temp = (int) (l % 60);
        time.append(StringUtil.leftPadding(String.valueOf(temp), "0", 2));
        time.append("分");
        return time.toString();
    }
    /**
     * <p>[概 要] 指定された値（分）から "9:99" の I-mode 用 XML のフォーマットに変換した文字列を作成し返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param l 指定された値（分）
     * @return "ZZ9時間99分"のフォーマットに変換した文字列
     */
    static String formatTimeForImode(long l) {

        if (l < 0) {
            l = 0;
        }
        StringBuffer time = new StringBuffer();
        int temp = (int) (l / 60);
        time.append(String.valueOf(temp));
        time.append(":");
        temp = (int) (l % 60);
        time.append(StringUtil.leftPadding(String.valueOf(temp), "0", 2));
        return time.toString();
    }
    /**
     * <p>[概 要] 指定された Date を "yyyy/MM/dd HH:mm:ss" パターンに編集した文字列から
     * 月、日、時の前ゼロは半角スペースに変換した文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param date Date
     * @return YYYY/MM/DD△HH:MM:SS に編集した文字列
     */
    static String formatDate(Date date) {

        if (date == null) {
            return "null";
        }
        //v2_2-15 変更行
        //SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        String stringDate = dateFormat.format(date);
        char[] charArray = stringDate.toCharArray();
        if (charArray[5] == '0') {
            charArray[5] = ' ';
        }
        if (charArray[8] == '0') {
            charArray[8] = ' ';
        }
        if (charArray[11] == '0') {
            charArray[11] = ' ';
        }
        return new String(charArray);
    }

    /**
     * <p>[概 要] 蓄電池名称文字列を "MS932" でエンコードを行いそのバイナリサイズが 60 以上の場合に
     * 60 以下にした文字列と "…" の文字列を追加した新しい文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 蓄電池名称
     * @param goki 号器
     * @return 蓄電池名称
     */
    static final String formatStrgbatNm(String value, int goki) {

        if (value == null) {
            value = "－";
        }
        final int BYTE_SIZE = 60;
        byte[] binary;
        try {
            binary = value.getBytes("MS932");
        } catch (UnsupportedEncodingException e) {
            binary = value.getBytes();
        }
        StringBuffer sb = new StringBuffer();
        int length = binary.length;
        if (BYTE_SIZE < length) {
            int byteSizeCounter = 0;
            char[] cStrValue = value.toCharArray();

            for (int j = 0; j < cStrValue.length; j++) {
                if (Byte.MIN_VALUE <= cStrValue[j]
                    && cStrValue[j] <= Byte.MAX_VALUE) {
                    // ASCII は 7 ビット 念のため半角カナも
                    // 1 バイト文字の場合 + 1
                    byteSizeCounter++;
                } else {
                    // マルチバイト文字の場合 + 2
                    byteSizeCounter += 2;
                }
                if (BYTE_SIZE == byteSizeCounter) {
                    sb.append(new String(cStrValue, 0, j + 1));
                    break;
                } else if (BYTE_SIZE < byteSizeCounter) {
                    sb.append(new String(cStrValue, 0, j));
                    sb.append(" ");
                    break;
                }
            }
            // 区切りのスペース
            sb.append(" ");
            // 号器 (省略なので"…")
            sb.append("…");
        } else {
            sb.append(StringUtil.rightPadding(value, " ", 60));
            // 区切りのスペース
            sb.append(" ");
            // 号器
            if (goki != NullValueConstants.INT_NULL) {
                sb.append(StringUtil.leftPadding(String.valueOf(goki), " ", 4));
            } else {
                // null の場合
                sb.append("-");
            }
        }
        return sb.toString();
    }
}

/*
 * $Log: TextHelper.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */